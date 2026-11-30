package aula.microservicos.ticket.dto;

import aula.microservicos.ticket.model.Categoria;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NovoChamadoRequest(
        @NotBlank String nomeCliente,
        @NotBlank @Email String email,
        @NotBlank String telefone,
        @NotNull Categoria categoria,
        @NotBlank String descricao) {
}
