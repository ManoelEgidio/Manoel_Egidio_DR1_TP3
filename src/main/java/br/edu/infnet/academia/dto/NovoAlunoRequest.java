package br.edu.infnet.academia.dto;

import br.edu.infnet.academia.domain.StatusAluno;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record NovoAlunoRequest(
        @NotBlank String nome,
        @NotBlank @Email String email,
        @NotNull @Past LocalDate dataNascimento,
        @NotNull StatusAluno status,
        @NotNull Long planoId) {
}
