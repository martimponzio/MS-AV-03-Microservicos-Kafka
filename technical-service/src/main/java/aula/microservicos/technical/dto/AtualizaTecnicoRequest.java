package aula.microservicos.technical.dto;

import aula.microservicos.technical.model.TipoConexao;

public record AtualizaTecnicoRequest(
        TipoConexao tipoConexao,
        Integer velocidadeContratada,
        Integer velocidadeInformada,
        Boolean possuiSinal,
        String enderecoInstalacao,
        Boolean necessitaVisita) {
}
