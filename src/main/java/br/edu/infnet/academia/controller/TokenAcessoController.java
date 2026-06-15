package br.edu.infnet.academia.controller;

import br.edu.infnet.academia.dto.TokenAcessoResponse;
import br.edu.infnet.academia.dto.ValidacaoTokenResponse;
import br.edu.infnet.academia.service.TokenAcessoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tokens")
@Tag(name = "Tokens de acesso", description = "Geração e validação de tokens temporários armazenados no Redis")
public class TokenAcessoController {
    private final TokenAcessoService service;

    public TokenAcessoController(TokenAcessoService service) {
        this.service = service;
    }

    @PostMapping("/aluno/{alunoId}")
    public TokenAcessoResponse gerar(@PathVariable Long alunoId) {
        return service.gerar(alunoId);
    }

    @GetMapping("/aluno/{alunoId}/validar")
    public ValidacaoTokenResponse validar(@PathVariable Long alunoId, @RequestParam String token) {
        return new ValidacaoTokenResponse(service.validar(alunoId, token));
    }
}
