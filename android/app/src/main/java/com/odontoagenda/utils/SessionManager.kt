package com.odontoagenda.utils

import android.content.Context
import android.content.SharedPreferences
import com.odontoagenda.models.Paciente

object SessionManager {
    private const val PREF_NAME = "OdontoAgendaSession"
    private const val KEY_PACIENTE_ID = "paciente_id"
    private const val KEY_PACIENTE_NOME = "paciente_nome"
    private const val KEY_PACIENTE_EMAIL = "paciente_email"
    private const val KEY_PACIENTE_TELEFONE = "paciente_telefone"
    private const val KEY_PACIENTE_CPF = "paciente_cpf"
    private const val KEY_LOGGED_IN = "logged_in"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun salvarSessao(context: Context, paciente: Paciente) {
        prefs(context).edit().apply {
            putLong(KEY_PACIENTE_ID, paciente.id ?: 0L)
            putString(KEY_PACIENTE_NOME, paciente.nome)
            putString(KEY_PACIENTE_EMAIL, paciente.email)
            putString(KEY_PACIENTE_TELEFONE, paciente.telefone)
            putString(KEY_PACIENTE_CPF, paciente.cpf)
            putBoolean(KEY_LOGGED_IN, true)
            apply()
        }
    }

    fun estaLogado(context: Context): Boolean =
        prefs(context).getBoolean(KEY_LOGGED_IN, false)

    fun getPacienteId(context: Context): Long =
        prefs(context).getLong(KEY_PACIENTE_ID, 0L)

    fun getPacienteNome(context: Context): String =
        prefs(context).getString(KEY_PACIENTE_NOME, "") ?: ""

    fun getPacienteEmail(context: Context): String =
        prefs(context).getString(KEY_PACIENTE_EMAIL, "") ?: ""

    fun getPacienteTelefone(context: Context): String =
        prefs(context).getString(KEY_PACIENTE_TELEFONE, "") ?: ""

    fun getPacienteCpf(context: Context): String =
        prefs(context).getString(KEY_PACIENTE_CPF, "") ?: ""

    fun logout(context: Context) {
        prefs(context).edit().clear().apply()
    }
}
