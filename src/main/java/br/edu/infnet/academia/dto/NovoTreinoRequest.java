package br.edu.infnet.academia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NovoTreinoRequest(
        @NotBlank String nome,
        @NotBlank String focoPrincipal,
        @NotNull Long instrutorId) {
}
