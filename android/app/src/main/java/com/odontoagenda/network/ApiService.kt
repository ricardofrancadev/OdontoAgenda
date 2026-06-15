package com.odontoagenda.network

import com.odontoagenda.models.Consulta
import com.odontoagenda.models.ConsultaRequest
import com.odontoagenda.models.LoginRequest
import com.odontoagenda.models.Paciente
import com.odontoagenda.models.StatusRequest
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ===== PACIENTES =====
    @GET("api/pacientes")
    suspend fun listarPacientes(): Response<List<Paciente>>

    @GET("api/pacientes/{id}")
    suspend fun buscarPaciente(@Path("id") id: Long): Response<Paciente>

    @POST("api/pacientes/cadastro")
    suspend fun cadastrarPaciente(@Body paciente: Paciente): Response<Paciente>

    @POST("api/pacientes/login")
    suspend fun login(@Body loginRequest: LoginRequest): Response<Paciente>

    @PUT("api/pacientes/{id}")
    suspend fun atualizarPaciente(@Path("id") id: Long, @Body paciente: Paciente): Response<Paciente>

    @DELETE("api/pacientes/{id}")
    suspend fun deletarPaciente(@Path("id") id: Long): Response<Void>

    // ===== CONSULTAS =====
    @GET("api/consultas")
    suspend fun listarConsultas(): Response<List<Consulta>>

    @GET("api/consultas/{id}")
    suspend fun buscarConsulta(@Path("id") id: Long): Response<Consulta>

    @GET("api/consultas/paciente/{pacienteId}")
    suspend fun listarConsultasPorPaciente(@Path("pacienteId") pacienteId: Long): Response<List<Consulta>>

    @POST("api/consultas")
    suspend fun agendarConsulta(@Body consulta: ConsultaRequest): Response<Consulta>

    @PUT("api/consultas/{id}")
    suspend fun atualizarConsulta(@Path("id") id: Long, @Body consulta: Consulta): Response<Consulta>

    @PATCH("api/consultas/{id}/cancelar")
    suspend fun cancelarConsulta(@Path("id") id: Long): Response<Map<String, String>>

    @PATCH("api/consultas/{id}/status")
    suspend fun atualizarStatus(@Path("id") id: Long, @Body status: StatusRequest): Response<Consulta>

    @DELETE("api/consultas/{id}")
    suspend fun deletarConsulta(@Path("id") id: Long): Response<Void>
}
