package br.edu.infnet.academia.config;

import br.edu.infnet.academia.domain.Instrutor;
import br.edu.infnet.academia.domain.Plano;
import br.edu.infnet.academia.repository.InstrutorRepository;
import br.edu.infnet.academia.repository.PlanoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DadosIniciaisConfig {

    @Bean
    CommandLineRunner carregarDadosIniciais(PlanoRepository planos, InstrutorRepository instrutores) {
        return args -> {
            if (!planos.existsByNome("Básico")) {
                planos.save(new Plano("Básico", new BigDecimal("99.90")));
            }
            if (!planos.existsByNome("Premium")) {
                planos.save(new Plano("Premium", new BigDecimal("159.90")));
            }
            if (!instrutores.existsByCref("CREF-0001-G/RJ")) {
                instrutores.save(new Instrutor("Carlos Silva", "CREF-0001-G/RJ"));
            }
            if (!instrutores.existsByCref("CREF-0002-G/RJ")) {
                instrutores.save(new Instrutor("Mariana Souza", "CREF-0002-G/RJ"));
            }
        };
    }
}
