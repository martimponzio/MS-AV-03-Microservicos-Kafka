package aula.microservicos.financial.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import aula.microservicos.financial.model.FormaPagamento;

public record AtualizaFinanceiroRequest(
        String numeroFatura,
        BigDecimal valorFatura,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        FormaPagamento formaPagamento) {
}
