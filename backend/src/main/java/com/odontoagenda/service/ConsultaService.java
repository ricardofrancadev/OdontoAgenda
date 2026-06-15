package com.odontoagenda.service;

import com.odontoagenda.model.Consulta;
import com.odontoagenda.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    public List<Consulta> listarTodas() {
        return consultaRepository.findAll();
    }

    public List<Consulta> listarPorPaciente(Long pacienteId) {
        return consultaRepository.findByPacienteId(pacienteId);
    }

    public List<Consulta> listarPorPacienteEStatus(Long pacienteId, String status) {
        return consultaRepository.findByPacienteIdAndStatus(pacienteId, status);
    }

    public Optional<Consulta> buscarPorId(Long id) {
        return consultaRepository.findById(id);
    }

    public Consulta agendar(Consulta consulta) {
        // Verifica conflito de horário
        List<Consulta> conflitos = consultaRepository.findByDentistaAndDataAndHorario(
                consulta.getDentista(), consulta.getData(), consulta.getHorario());
        if (!conflitos.isEmpty()) {
            throw new RuntimeException("Horário já ocupado para este dentista");
        }
        consulta.setStatus("AGENDADA");
        return consultaRepository.save(consulta);
    }

    public Consulta atualizarStatus(Long id, String status) {
        return consultaRepository.findById(id).map(consulta -> {
            consulta.setStatus(status);
            return consultaRepository.save(consulta);
        }).orElseThrow(() -> new RuntimeException("Consulta não encontrada"));
    }

    public Consulta atualizar(Long id, Consulta consultaAtualizada) {
        return consultaRepository.findById(id).map(consulta -> {
            consulta.setEspecialidade(consultaAtualizada.getEspecialidade());
            consulta.setDentista(consultaAtualizada.getDentista());
            consulta.setData(consultaAtualizada.getData());
            consulta.setHorario(consultaAtualizada.getHorario());
            consulta.setObservacoes(consultaAtualizada.getObservacoes());
            consulta.setStatus(consultaAtualizada.getStatus());
            return consultaRepository.save(consulta);
        }).orElseThrow(() -> new RuntimeException("Consulta não encontrada"));
    }

    public void cancelar(Long id) {
        consultaRepository.findById(id).map(consulta -> {
            consulta.setStatus("CANCELADA");
            return consultaRepository.save(consulta);
        }).orElseThrow(() -> new RuntimeException("Consulta não encontrada"));
    }

    public void deletar(Long id) {
        consultaRepository.deleteById(id);
    }
}
