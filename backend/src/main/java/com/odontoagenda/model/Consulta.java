package com.odontoagenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "consultas")
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Paciente é obrigatório")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @NotBlank(message = "Especialidade é obrigatória")
    @Column(nullable = false)
    private String especialidade;

    @NotBlank(message = "Dentista é obrigatório")
    @Column(nullable = false)
    private String dentista;

    @NotBlank(message = "Data é obrigatória")
    @Column(nullable = false)
    private String data;

    @NotBlank(message = "Horário é obrigatório")
    @Column(nullable = false)
    private String horario;

    @Column
    private String observacoes;

    @Column(nullable = false)
    private String status = "AGENDADA";

    @Column(name = "aceita_notificacao")
    private Boolean aceitaNotificacao = true;

    public Consulta() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getDentista() { return dentista; }
    public void setDentista(String dentista) { this.dentista = dentista; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Boolean getAceitaNotificacao() { return aceitaNotificacao; }
    public void setAceitaNotificacao(Boolean aceitaNotificacao) { this.aceitaNotificacao = aceitaNotificacao; }
}