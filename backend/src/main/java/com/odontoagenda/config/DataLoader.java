package com.odontoagenda.config;

import com.odontoagenda.model.Paciente;
import com.odontoagenda.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Bean
    public CommandLineRunner loadData() {
        return args -> {
            // Paciente de demonstração
            if (!pacienteRepository.existsByEmail("joao@email.com")) {
                Paciente p1 = new Paciente();
                p1.setNome("João Silva");
                p1.setCpf("123.456.789-00");
                p1.setEmail("joao@email.com");
                p1.setTelefone("(21) 99999-0001");
                p1.setSenha("123456");
                p1.setDataNascimento("1990-05-15");
                pacienteRepository.save(p1);
            }

            if (!pacienteRepository.existsByEmail("maria@email.com")) {
                Paciente p2 = new Paciente();
                p2.setNome("Maria Oliveira");
                p2.setCpf("987.654.321-00");
                p2.setEmail("maria@email.com");
                p2.setTelefone("(21) 99999-0002");
                p2.setSenha("123456");
                p2.setDataNascimento("1985-11-22");
                pacienteRepository.save(p2);
            }

            System.out.println("✅ OdontoAgenda iniciado com sucesso!");
            System.out.println("📋 Swagger UI: http://localhost:8080/swagger-ui.html");
            System.out.println("🗄️  H2 Console: http://localhost:8080/h2-console");
        };
    }
}
