package com.odontoagenda.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.odontoagenda.databinding.ActivityCadastroBinding
import com.odontoagenda.models.Paciente
import com.odontoagenda.network.RetrofitClient
import com.odontoagenda.utils.SessionManager
import kotlinx.coroutines.launch

class CadastroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCadastroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCadastroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Cadastro"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.btnCadastrar.setOnClickListener { realizarCadastro() }
    }

    private fun realizarCadastro() {
        val nome = binding.etNome.text.toString().trim()
        val cpf = binding.etCpf.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val telefone = binding.etTelefone.text.toString().trim()
        val senha = binding.etSenha.text.toString().trim()
        val confirmaSenha = binding.etConfirmaSenha.text.toString().trim()
        val dataNasc = binding.etDataNascimento.text.toString().trim()

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty() || telefone.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos obrigatórios", Toast.LENGTH_SHORT).show()
            return
        }

        if (senha != confirmaSenha) {
            Toast.makeText(this, "As senhas não coincidem", Toast.LENGTH_SHORT).show()
            return
        }

        if (senha.length < 6) {
            Toast.makeText(this, "A senha deve ter ao menos 6 caracteres", Toast.LENGTH_SHORT).show()
            return
        }

        setLoading(true)

        val paciente = Paciente(
            nome = nome,
            cpf = cpf,
            email = email,
            telefone = telefone,
            senha = senha,
            dataNascimento = dataNasc.ifEmpty { null }
        )

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.cadastrarPaciente(paciente)
                if (response.isSuccessful && response.body() != null) {
                    SessionManager.salvarSessao(this@CadastroActivity, response.body()!!)
                    Toast.makeText(this@CadastroActivity, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@CadastroActivity, HomeActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@CadastroActivity, "Erro: CPF ou e-mail já cadastrado", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@CadastroActivity, "Erro de conexão. Verifique o servidor.", Toast.LENGTH_LONG).show()
            } finally {
                setLoading(false)
            }
        }
    }

    private fun setLoading(loading: Boolean) {
        binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        binding.btnCadastrar.isEnabled = !loading
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
