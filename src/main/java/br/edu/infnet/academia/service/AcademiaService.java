package br.edu.infnet.academia.service;

import br.edu.infnet.academia.domain.Aluno;
import br.edu.infnet.academia.domain.Instrutor;
import br.edu.infnet.academia.domain.Plano;
import br.edu.infnet.academia.domain.StatusAluno;
import br.edu.infnet.academia.domain.Treino;
import br.edu.infnet.academia.dto.NovoAlunoRequest;
import br.edu.infnet.academia.dto.NovoTreinoRequest;
import br.edu.infnet.academia.dto.RankingAlunoResponse;
import br.edu.infnet.academia.repository.AlunoRepository;
import br.edu.infnet.academia.repository.InstrutorRepository;
import br.edu.infnet.academia.repository.PlanoRepository;
import br.edu.infnet.academia.repository.TreinoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AcademiaService {
    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;
    private final TreinoRepository treinoRepository;
    private final InstrutorRepository instrutorRepository;

    public AcademiaService(AlunoRepository alunoRepository, PlanoRepository planoRepository,
                           TreinoRepository treinoRepository, InstrutorRepository instrutorRepository) {
        this.alunoRepository = alunoRepository;
        this.planoRepository = planoRepository;
        this.treinoRepository = treinoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    @Transactional
    public Aluno cadastrarAluno(NovoAlunoRequest request) {
        Plano plano = planoRepository.findById(request.planoId())
                .orElseThrow(() -> new EntityNotFoundException("Plano não encontrado: " + request.planoId()));
        Aluno aluno = new Aluno();
        aluno.setNome(request.nome());
        aluno.setEmail(request.email());
        aluno.setDataNascimento(request.dataNascimento());
        aluno.setStatus(request.status());
        aluno.setPlano(plano);
        return alunoRepository.save(aluno);
    }

    @Transactional
    public Treino cadastrarTreino(NovoTreinoRequest request) {
        Instrutor instrutor = instrutorRepository.findById(request.instrutorId())
                .orElseThrow(() -> new EntityNotFoundException("Instrutor não encontrado: " + request.instrutorId()));
        Treino treino = new Treino();
        treino.setNome(request.nome());
        treino.setFocoPrincipal(request.focoPrincipal());
        treino.setInstrutor(instrutor);
        return treinoRepository.save(treino);
    }

    @Transactional(readOnly = true)
    public List<Aluno> listarAlunosAtivos() {
        return alunoRepository.findByStatus(StatusAluno.ATIVO);
    }

    @Transactional(readOnly = true)
    public List<RankingAlunoResponse> obterRanking() {
        return alunoRepository.buscarRankingPorTreinosConcluidos();
    }
}
