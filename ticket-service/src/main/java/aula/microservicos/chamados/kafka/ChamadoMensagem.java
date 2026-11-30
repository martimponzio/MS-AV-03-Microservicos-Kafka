package aula.microservicos.chamados.kafka;

public record ChamadoMensagem(
        Long id,
        String nomeCliente,
        String descricao) {
}
