package br.edu.infnet.academia.service;

import br.edu.infnet.academia.dto.TokenAcessoResponse;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
public class TokenAcessoService {
    private static final Duration VALIDADE = Duration.ofMinutes(5);
    private static final String PREFIXO = "acesso:aluno:";

    private final StringRedisTemplate redisTemplate;

    public TokenAcessoService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public TokenAcessoResponse gerar(Long alunoId) {
        String token = UUID.randomUUID().toString();
        redisTemplate.opsForValue().set(chave(alunoId), token, VALIDADE);
        return new TokenAcessoResponse(alunoId, token, VALIDADE.toSeconds());
    }

    public boolean validar(Long alunoId, String token) {
        String tokenArmazenado = redisTemplate.opsForValue().get(chave(alunoId));
        return tokenArmazenado != null && tokenArmazenado.equals(token);
    }

    private String chave(Long alunoId) {
        return PREFIXO + alunoId;
    }
}
