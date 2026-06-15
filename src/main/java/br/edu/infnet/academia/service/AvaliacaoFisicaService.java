package br.edu.infnet.academia.service;

import br.edu.infnet.academia.document.AvaliacaoFisica;
import br.edu.infnet.academia.repository.AvaliacaoFisicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvaliacaoFisicaService {
    private final AvaliacaoFisicaRepository repository;

    public AvaliacaoFisicaService(AvaliacaoFisicaRepository repository) {
        this.repository = repository;
    }

    public AvaliacaoFisica cadastrar(AvaliacaoFisica avaliacao) {
        return repository.save(avaliacao);
    }

    public List<AvaliacaoFisica> listarPorAluno(Long alunoId) {
        return repository.findByAlunoId(alunoId);
    }
}
