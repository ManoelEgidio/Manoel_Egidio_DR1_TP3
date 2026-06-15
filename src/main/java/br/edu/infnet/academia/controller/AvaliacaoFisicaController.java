package br.edu.infnet.academia.controller;

import br.edu.infnet.academia.document.AvaliacaoFisica;
import br.edu.infnet.academia.service.AvaliacaoFisicaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/avaliacoes")
@Tag(name = "Avaliações físicas", description = "Histórico de avaliações físicas armazenado no MongoDB")
public class AvaliacaoFisicaController {
    private final AvaliacaoFisicaService service;

    public AvaliacaoFisicaController(AvaliacaoFisicaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AvaliacaoFisica cadastrar(@RequestBody AvaliacaoFisica avaliacao) {
        return service.cadastrar(avaliacao);
    }

    @GetMapping("/aluno/{alunoId}")
    public List<AvaliacaoFisica> listarPorAluno(@PathVariable Long alunoId) {
        return service.listarPorAluno(alunoId);
    }
}
