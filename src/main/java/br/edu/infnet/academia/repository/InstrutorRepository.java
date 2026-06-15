package br.edu.infnet.academia.repository;

import br.edu.infnet.academia.domain.Instrutor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstrutorRepository extends JpaRepository<Instrutor, Long> {
    boolean existsByCref(String cref);
}
