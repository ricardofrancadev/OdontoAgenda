package com.odontoagenda.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.odontoagenda.R
import com.odontoagenda.databinding.ActivityAgendarConsultaBinding
import com.odontoagenda.models.ConsultaRequest
import com.odontoagenda.models.PacienteRef
import com.odontoagenda.network.RetrofitClient
import com.odontoagenda.utils.SessionManager
import kotlinx.coroutines.launch
import java.util.Calendar

class AgendarConsultaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAgendarConsultaBinding

    private val especialidades = listOf(
        "Clínico Geral", "Ortodontia", "Endodontia", "Periodontia",
        "Implantodontia", "Estética Dental", "Odontopediatria", "Cirurgia"
    )

    private val dentistas = listOf(
        "Dr. Carlos Mendes", "Dra. Ana Beatriz", "Dr. Ricardo Lima",
        "Dra. Fernanda Costa", "Dr. Paulo Souza"
    )

    private val horarios = listOf(
        "08:00", "08:30", "09:00", "09:30", "10:00", "10:30",
        "11:00", "11:30", "14:00", "14:30", "15:00", "15:30",
        "16:00", "16:30", "17:00", "17:30"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAgendarConsultaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Agendar Consulta"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        configurarSpinners()
        configurarDatePicker()

        binding.btnAgendar.setOnClickListener { agendarConsulta() }
    }

    private fun configurarSpinners() {
        binding.spinnerEspecialidade.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, especialidades
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        binding.spinnerDentista.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, dentistas
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        binding.spinnerHorario.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, horarios
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
    }

    private fun configurarDatePicker() {
        binding.etData.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    binding.etData.setText(String.format("%02d/%02d/%04d", day, month + 1, year))
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).also { it.datePicker.minDate = System.currentTimeMillis() }.show()
        }
    }

    private fun agendarConsulta() {
        val data = binding.etData.text.toString().trim()
        val observacoes = binding.etObservacoes.text.toString().trim()
        val aceitaNotif = binding.switchNotificacao.isChecked

        if (data.isEmpty()) {
            Toast.makeText(this, "Selecione uma data", Toast.LENGTH_SHORT).show()
            return
        }

        // Converter data de DD/MM/YYYY para YYYY-MM-DD
        val partes = data.split("/")
        val dataFormatada = "${partes[2]}-${partes[1]}-${partes[0]}"

        val pacienteId = SessionManager.getPacienteId(this)
        val especialidade = binding.spinnerEspecialidade.selectedItem.toString()
        val dentista = binding.spinnerDentista.selectedItem.toString()
        val horario = binding.spinnerHorario.selectedItem.toString()

        setLoading(true)

        val consulta = ConsultaRequest(
            paciente = PacienteRef(pacienteId),
            especialidade = especialidade,
            dentista = dentista,
            data = dataFormatada,
            horario = horario,
            observacoes = observacoes.ifEmpty { null },
            aceitaNotificacao = aceitaNotif
        )

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.agendarConsulta(consulta)
                if (response.isSuccessful) {
                    Toast.makeText(this@AgendarConsultaActivity,
                        "Consulta agendada com sucesso!", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@AgendarConsultaActivity,
                        "Horário indisponível. Escolha outro.", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@AgendarConsultaActivity,
                    "Erro de conexão. Verifique o servidor.", Toast.LENGTH_LONG).show()
            } finally {
                setLoading(false)
            }
        }
    }

    private fun setLoading(loading: Boolean) {
        binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        binding.btnAgendar.isEnabled = !loading
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
