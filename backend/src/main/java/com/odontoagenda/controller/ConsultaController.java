package com.odontoagenda.controller;

import com.odontoagenda.model.Consulta;
import com.odontoagenda.service.ConsultaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/consultas")
@CrossOrigin(origins = "*")
@Tag(name = "Consultas", description = "Endpoints para gerenciamento de consultas")
public class ConsultaController {

    @Autowired
    private ConsultaService consultaService;

    @GetMapping
    @Operation(summary = "Listar todas as consultas")
    public ResponseEntity<List<Consulta>> listarTodas() {
        return ResponseEntity.ok(consultaService.listarTodas());
    }

    @GetMapping("/paciente/{pacienteId}")
    @Operation(summary = "Listar consultas de um paciente")
    public ResponseEntity<List<Consulta>> listarPorPaciente(@PathVariable Long pacienteId) {
        return ResponseEntity.ok(consultaService.listarPorPaciente(pacienteId));
    }

    @GetMapping("/paciente/{pacienteId}/status/{status}")
    @Operation(summary = "Listar consultas de um paciente filtrando por status")
    public ResponseEntity<List<Consulta>> listarPorPacienteEStatus(
            @PathVariable Long pacienteId,
            @PathVariable String status) {
        return ResponseEntity.ok(consultaService.listarPorPacienteEStatus(pacienteId, status));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar consulta por ID")
    public ResponseEntity<Consulta> buscarPorId(@PathVariable Long id) {
        Optional<Consulta> consulta = consultaService.buscarPorId(id);
        return consulta.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Agendar nova consulta")
    public ResponseEntity<?> agendar(@RequestBody Consulta consulta) {
        try {
            Consulta nova = consultaService.agendar(consulta);
            return ResponseEntity.status(HttpStatus.CREATED).body(nova);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar consulta")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Consulta consulta) {
        try {
            Consulta atualizada = consultaService.atualizar(id, consulta);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualizar status da consulta")
    public ResponseEntity<?> atualizarStatus(@PathVariable Long id,
                                              @RequestBody Map<String, String> body) {
        try {
            String status = body.get("status");
            Consulta atualizada = consultaService.atualizarStatus(id, status);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar consulta")
    public ResponseEntity<?> cancelar(@PathVariable Long id) {
        try {
            consultaService.cancelar(id);
            return ResponseEntity.ok(Map.of("mensagem", "Consulta cancelada com sucesso"));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover consulta")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        consultaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
