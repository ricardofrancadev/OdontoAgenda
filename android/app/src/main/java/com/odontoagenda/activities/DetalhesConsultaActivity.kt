package com.odontoagenda.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.odontoagenda.databinding.ActivityDetalhesConsultaBinding
import com.odontoagenda.network.RetrofitClient
import kotlinx.coroutines.launch

class DetalhesConsultaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalhesConsultaBinding
    private var consultaId: Long = 0

    companion object {
        const val EXTRA_CONSULTA_ID = "consulta_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalhesConsultaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Detalhes da Consulta"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        consultaId = intent.getLongExtra(EXTRA_CONSULTA_ID, 0)
        carregarDetalhes()

        // Intent implícita: abrir mapa com endereço da clínica
        binding.btnVerMapa.setOnClickListener {
            val uri = Uri.parse("geo:0,0?q=Clínica+OdontoAgenda+Rio+de+Janeiro")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                // Fallback: abre no browser
                val webIntent = Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://maps.google.com/?q=Clínica+Odontológica+Rio+de+Janeiro"))
                startActivity(webIntent)
            }
        }

        // Intent implícita: compartilhar consulta
        binding.btnCompartilhar.setOnClickListener {
            compartilharConsulta()
        }

        binding.btnCancelar.setOnClickListener {
            confirmarCancelamento()
        }
    }

    private fun carregarDetalhes() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.buscarConsulta(consultaId)
                if (response.isSuccessful && response.body() != null) {
                    val c = response.body()!!
                    binding.tvEspecialidade.text = c.especialidade
                    binding.tvDentista.text = c.dentista
                    binding.tvData.text = formatarData(c.data)
                    binding.tvHorario.text = c.horario
                    binding.tvStatus.text = c.status
                    binding.tvObservacoes.text = c.observacoes ?: "Nenhuma observação"

                    val corStatus = when (c.status) {
                        "AGENDADA" -> getColor(android.R.color.holo_blue_dark)
                        "CONFIRMADA" -> getColor(android.R.color.holo_green_dark)
                        "CANCELADA" -> getColor(android.R.color.holo_red_dark)
                        "REALIZADA" -> getColor(android.R.color.darker_gray)
                        else -> getColor(android.R.color.holo_blue_dark)
                    }
                    binding.tvStatus.setTextColor(corStatus)

                    // Esconde botão cancelar se já cancelada ou realizada
                    if (c.status == "CANCELADA" || c.status == "REALIZADA") {
                        binding.btnCancelar.visibility = View.GONE
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(this@DetalhesConsultaActivity,
                    "Erro ao carregar detalhes", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun confirmarCancelamento() {
        AlertDialog.Builder(this)
            .setTitle("Cancelar Consulta")
            .setMessage("Tem certeza que deseja cancelar esta consulta?")
            .setPositiveButton("Sim, cancelar") { _, _ -> cancelarConsulta() }
            .setNegativeButton("Não", null)
            .show()
    }

    private fun cancelarConsulta() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.cancelarConsulta(consultaId)
                if (response.isSuccessful) {
                    Toast.makeText(this@DetalhesConsultaActivity,
                        "Consulta cancelada", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } catch (e: Exception) {
                Toast.makeText(this@DetalhesConsultaActivity,
                    "Erro ao cancelar consulta", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun compartilharConsulta() {
        val texto = "Minha consulta na OdontoAgenda:\n" +
                "📅 ${binding.tvData.text} às ${binding.tvHorario.text}\n" +
                "👨‍⚕️ ${binding.tvDentista.text}\n" +
                "🦷 ${binding.tvEspecialidade.text}"

        // Intent implícita de compartilhamento
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, texto)
        }
        startActivity(Intent.createChooser(shareIntent, "Compartilhar consulta"))
    }

    private fun formatarData(data: String): String {
        return try {
            val partes = data.split("-")
            "${partes[2]}/${partes[1]}/${partes[0]}"
        } catch (e: Exception) {
            data
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
