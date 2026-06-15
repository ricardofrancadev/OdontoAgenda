package com.odontoagenda.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.odontoagenda.activities.DetalhesConsultaActivity
import com.odontoagenda.adapters.ConsultaAdapter
import com.odontoagenda.databinding.FragmentConsultasBinding
import com.odontoagenda.network.RetrofitClient
import com.odontoagenda.utils.SessionManager
import kotlinx.coroutines.launch

class ConsultasFragment : Fragment() {

    private var _binding: FragmentConsultasBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: ConsultaAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentConsultasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ConsultaAdapter { consulta ->
            val intent = Intent(requireContext(), DetalhesConsultaActivity::class.java)
            intent.putExtra(DetalhesConsultaActivity.EXTRA_CONSULTA_ID, consulta.id)
            startActivity(intent)
        }

        binding.recyclerConsultas.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerConsultas.adapter = adapter

        binding.swipeRefresh.setOnRefreshListener { carregarConsultas() }

        // Filtros por RadioButton
        binding.rgFiltro.setOnCheckedChangeListener { _, _ -> carregarConsultas() }

        carregarConsultas()
    }

    fun carregarConsultas() {
        val pacienteId = SessionManager.getPacienteId(requireContext())
        binding.progressBar.visibility = View.VISIBLE
        binding.tvVazio.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.listarConsultasPorPaciente(pacienteId)
                if (response.isSuccessful) {
                    var consultas = response.body() ?: emptyList()

                    // Aplicar filtro
                    consultas = when (binding.rgFiltro.checkedRadioButtonId) {
                        com.odontoagenda.R.id.rbAtivas -> consultas.filter {
                            it.status == "AGENDADA" || it.status == "CONFIRMADA"
                        }
                        com.odontoagenda.R.id.rbCanceladas -> consultas.filter {
                            it.status == "CANCELADA"
                        }
                        com.odontoagenda.R.id.rbRealizadas -> consultas.filter {
                            it.status == "REALIZADA"
                        }
                        else -> consultas
                    }

                    adapter.submitList(consultas)

                    if (consultas.isEmpty()) {
                        binding.tvVazio.visibility = View.VISIBLE
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Erro ao carregar consultas", Toast.LENGTH_SHORT).show()
            } finally {
                binding.progressBar.visibility = View.GONE
                binding.swipeRefresh.isRefreshing = false
            }
        }
    }

    override fun onResume() {
        super.onResume()
        carregarConsultas()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
