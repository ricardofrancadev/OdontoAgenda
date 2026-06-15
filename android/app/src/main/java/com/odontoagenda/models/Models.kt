package com.odontoagenda.models

import com.google.gson.annotations.SerializedName

data class Paciente(
    val id: Long? = null,
    val nome: String = "",
    val cpf: String = "",
    val email: String = "",
    val telefone: String = "",
    val senha: String = "",
    @SerializedName("dataNascimento")
    val dataNascimento: String? = null
)

data class Consulta(
    val id: Long? = null,
    val paciente: Paciente? = null,
    val especialidade: String = "",
    val dentista: String = "",
    val data: String = "",
    val horario: String = "",
    val observacoes: String? = null,
    val status: String = "AGENDADA",
    @SerializedName("aceitaNotificacao")
    val aceitaNotificacao: Boolean = true
)

data class LoginRequest(
    val email: String,
    val senha: String
)

data class StatusRequest(
    val status: String
)

data class ApiError(
    val erro: String
)

// Classe para agendar consulta sem carregar objeto Paciente completo
data class ConsultaRequest(
    val paciente: PacienteRef,
    val especialidade: String,
    val dentista: String,
    val data: String,
    val horario: String,
    val observacoes: String?,
    val status: String = "AGENDADA",
    val aceitaNotificacao: Boolean = true
)

data class PacienteRef(
    val id: Long
)
