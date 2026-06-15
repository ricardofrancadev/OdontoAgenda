package com.odontoagenda.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.odontoagenda.R
import com.odontoagenda.databinding.ItemConsultaBinding
import com.odontoagenda.models.Consulta

class ConsultaAdapter(
    private val onItemClick: (Consulta) -> Unit
) : ListAdapter<Consulta, ConsultaAdapter.ConsultaViewHolder>(ConsultaDiffCallback()) {

    inner class ConsultaViewHolder(private val binding: ItemConsultaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(consulta: Consulta) {
            binding.tvEspecialidade.text = consulta.especialidade
            binding.tvDentista.text = consulta.dentista
            binding.tvDataHorario.text = "${formatarData(consulta.data)} às ${consulta.horario}"
            binding.tvStatus.text = consulta.status

            val corStatus = when (consulta.status) {
                "AGENDADA" -> itemView.context.getColor(R.color.status_agendada)
                "CONFIRMADA" -> itemView.context.getColor(R.color.status_confirmada)
                "CANCELADA" -> itemView.context.getColor(R.color.status_cancelada)
                "REALIZADA" -> itemView.context.getColor(R.color.status_realizada)
                else -> itemView.context.getColor(R.color.status_agendada)
            }
            binding.tvStatus.setTextColor(corStatus)
            binding.viewStatusBar.setBackgroundColor(corStatus)

            val icone = when (consulta.especialidade) {
                "Ortodontia" -> R.drawable.ic_tooth
                "Endodontia" -> R.drawable.ic_tooth
                "Cirurgia" -> R.drawable.ic_tooth
                else -> R.drawable.ic_tooth
            }
            binding.ivIcone.setImageResource(icone)

            binding.root.setOnClickListener { onItemClick(consulta) }
        }

        private fun formatarData(data: String): String {
            return try {
                val partes = data.split("-")
                "${partes[2]}/${partes[1]}/${partes[0]}"
            } catch (e: Exception) { data }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConsultaViewHolder {
        val binding = ItemConsultaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ConsultaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ConsultaViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ConsultaDiffCallback : DiffUtil.ItemCallback<Consulta>() {
        override fun areItemsTheSame(oldItem: Consulta, newItem: Consulta) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Consulta, newItem: Consulta) = oldItem == newItem
    }
}
