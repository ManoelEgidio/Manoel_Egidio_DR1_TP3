package br.edu.infnet.academia.repository;

import br.edu.infnet.academia.domain.Treino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TreinoRepository extends JpaRepository<Treino, Long> {
}
