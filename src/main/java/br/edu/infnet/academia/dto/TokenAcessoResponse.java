package br.edu.infnet.academia.dto;

public record TokenAcessoResponse(Long alunoId, String token, long validadeSegundos) {
}
