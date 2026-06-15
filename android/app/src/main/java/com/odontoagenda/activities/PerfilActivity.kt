package com.odontoagenda.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.odontoagenda.databinding.ActivityPerfilBinding
import com.odontoagenda.models.Paciente
import com.odontoagenda.network.RetrofitClient
import com.odontoagenda.utils.SessionManager
import kotlinx.coroutines.launch

class PerfilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPerfilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPerfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Meu Perfil"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        carregarPerfil()

        binding.btnSalvar.setOnClickListener { salvarPerfil() }
        binding.btnSair.setOnClickListener { confirmarLogout() }
    }

    private fun carregarPerfil() {
        binding.etNome.setText(SessionManager.getPacienteNome(this))
        binding.etEmail.setText(SessionManager.getPacienteEmail(this))
        binding.etTelefone.setText(SessionManager.getPacienteTelefone(this))
        binding.tvCpf.text = SessionManager.getPacienteCpf(this)
    }

    private fun salvarPerfil() {
        val nome = binding.etNome.text.toString().trim()
        val telefone = binding.etTelefone.text.toString().trim()

        if (nome.isEmpty() || telefone.isEmpty()) {
            Toast.makeText(this, "Preencha os campos obrigatórios", Toast.LENGTH_SHORT).show()
            return
        }

        val pacienteId = SessionManager.getPacienteId(this)
        val pacienteAtualizado = Paciente(
            nome = nome,
            cpf = SessionManager.getPacienteCpf(this),
            email = SessionManager.getPacienteEmail(this),
            telefone = telefone,
            senha = ""
        )

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.atualizarPaciente(pacienteId, pacienteAtualizado)
                if (response.isSuccessful && response.body() != null) {
                    SessionManager.salvarSessao(this@PerfilActivity, response.body()!!)
                    Toast.makeText(this@PerfilActivity, "Perfil atualizado!", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@PerfilActivity, "Erro ao atualizar perfil", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun confirmarLogout() {
        AlertDialog.Builder(this)
            .setTitle("Sair")
            .setMessage("Deseja sair da sua conta?")
            .setPositiveButton("Sair") { _, _ ->
                SessionManager.logout(this)
                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
