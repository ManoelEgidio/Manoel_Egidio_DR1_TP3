package br.edu.infnet.academia.controller;

import br.edu.infnet.academia.domain.Aluno;
import br.edu.infnet.academia.domain.Treino;
import br.edu.infnet.academia.dto.NovoAlunoRequest;
import br.edu.infnet.academia.dto.NovoTreinoRequest;
import br.edu.infnet.academia.dto.RankingAlunoResponse;
import br.edu.infnet.academia.service.AcademiaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Dados relacionais", description = "Cadastro de alunos e treinos, listagem de alunos ativos e ranking")
public class AcademiaController {
    private final AcademiaService service;

    public AcademiaController(AcademiaService service) {
        this.service = service;
    }

    @PostMapping("/alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno cadastrarAluno(@Valid @RequestBody NovoAlunoRequest request) {
        return service.cadastrarAluno(request);
    }

    @GetMapping("/alunos/ativos")
    public List<Aluno> listarAtivos() {
        return service.listarAlunosAtivos();
    }

    @PostMapping("/treinos")
    @ResponseStatus(HttpStatus.CREATED)
    public Treino cadastrarTreino(@Valid @RequestBody NovoTreinoRequest request) {
        return service.cadastrarTreino(request);
    }

    @GetMapping("/alunos/ranking")
    public List<RankingAlunoResponse> ranking() {
        return service.obterRanking();
    }
}
