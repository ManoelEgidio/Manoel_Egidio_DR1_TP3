package br.edu.infnet.academia.repository;

import br.edu.infnet.academia.domain.Plano;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanoRepository extends JpaRepository<Plano, Long> {
    boolean existsByNome(String nome);
}
