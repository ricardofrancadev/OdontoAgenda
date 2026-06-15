package com.odontoagenda.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.odontoagenda.activities.AgendarConsultaActivity
import com.odontoagenda.databinding.FragmentInicioBinding
import com.odontoagenda.network.RetrofitClient
import com.odontoagenda.utils.SessionManager
import kotlinx.coroutines.launch

class InicioFragment : Fragment() {

    private var _binding: FragmentInicioBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentInicioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nome = SessionManager.getPacienteNome(requireContext())
        binding.tvSaudacao.text = "Olá, ${nome.split(" ").firstOrNull() ?: nome}! 👋"

        carregarProximaConsulta()

        binding.btnAgendarNovo.setOnClickListener {
            startActivity(Intent(requireContext(), AgendarConsultaActivity::class.java))
        }
    }

    private fun carregarProximaConsulta() {
        val pacienteId = SessionManager.getPacienteId(requireContext())
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.listarConsultasPorPaciente(pacienteId)
                if (response.isSuccessful) {
                    val consultas = response.body() ?: emptyList()
                    val proxima = consultas.filter {
                        it.status == "AGENDADA" || it.status == "CONFIRMADA"
                    }.firstOrNull()

                    if (proxima != null) {
                        binding.cardProximaConsulta.visibility = View.VISIBLE
                        binding.tvProximaEspecialidade.text = proxima.especialidade
                        binding.tvProximaDentista.text = proxima.dentista
                        binding.tvProximaData.text = "${formatarData(proxima.data)} às ${proxima.horario}"
                        binding.tvProximaStatus.text = proxima.status
                        binding.tvSemConsultas.visibility = View.GONE
                    } else {
                        binding.cardProximaConsulta.visibility = View.GONE
                        binding.tvSemConsultas.visibility = View.VISIBLE
                    }

                    binding.tvTotalConsultas.text = "${consultas.size} consulta(s) no total"
                }
            } catch (e: Exception) {
                binding.tvTotalConsultas.text = "Sem conexão com o servidor"
            }
        }
    }

    private fun formatarData(data: String): String {
        return try {
            val partes = data.split("-")
            "${partes[2]}/${partes[1]}/${partes[0]}"
        } catch (e: Exception) { data }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
