package com.odontoagenda.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.odontoagenda.activities.LoginActivity
import com.odontoagenda.activities.PerfilActivity
import com.odontoagenda.databinding.FragmentPerfilBinding
import com.odontoagenda.utils.SessionManager

class PerfilFragment : Fragment() {

    private var _binding: FragmentPerfilBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPerfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ctx = requireContext()
        binding.tvNome.text = SessionManager.getPacienteNome(ctx)
        binding.tvEmail.text = SessionManager.getPacienteEmail(ctx)
        binding.tvTelefone.text = SessionManager.getPacienteTelefone(ctx)

        binding.btnEditarPerfil.setOnClickListener {
            startActivity(Intent(ctx, PerfilActivity::class.java))
        }

        // Intent implícita: enviar e-mail para a clínica
        binding.btnContatoEmail.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:contato@odontoagenda.com")
                putExtra(Intent.EXTRA_SUBJECT, "Contato OdontoAgenda")
            }
            startActivity(Intent.createChooser(emailIntent, "Enviar e-mail"))
        }

        // Intent implícita: ligar para a clínica
        binding.btnContatoTelefone.setOnClickListener {
            val callIntent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+552133334444")
            }
            startActivity(callIntent)
        }

        // Intent implícita: abrir site da clínica
        binding.btnSite.setOnClickListener {
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.odontoagenda.com.br"))
            startActivity(webIntent)
        }

        binding.btnSair.setOnClickListener {
            AlertDialog.Builder(ctx)
                .setTitle("Sair")
                .setMessage("Deseja sair da sua conta?")
                .setPositiveButton("Sair") { _, _ ->
                    SessionManager.logout(ctx)
                    val intent = Intent(ctx, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
