package br.edu.infnet.academia.repository;

import br.edu.infnet.academia.domain.Aluno;
import br.edu.infnet.academia.domain.StatusAluno;
import br.edu.infnet.academia.dto.RankingAlunoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    List<Aluno> findByStatus(StatusAluno status);

    @Query("""
            select new br.edu.infnet.academia.dto.RankingAlunoResponse(a.id, a.nome, count(at.id))
            from Aluno a
            join a.treinos at
            where at.concluido = true
            group by a.id, a.nome
            order by count(at.id) desc, a.nome asc
            """)
    List<RankingAlunoResponse> buscarRankingPorTreinosConcluidos();
}
