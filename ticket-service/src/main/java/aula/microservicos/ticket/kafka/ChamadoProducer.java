package aula.microservicos.ticket.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import aula.microservicos.chamados.kafka.ChamadoMensagem;
import aula.microservicos.ticket.model.Categoria;

@Service
public class ChamadoProducer {

    private final KafkaTemplate<String, ChamadoMensagem> kafkaTemplate;
    private final String topicoTecnico;
    private final String topicoFinanceiro;

    public ChamadoProducer(
            KafkaTemplate<String, ChamadoMensagem> kafkaTemplate,
            @Value("${topic.chamado.tecnico}") String topicoTecnico,
            @Value("${topic.chamado.financeiro}") String topicoFinanceiro) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicoTecnico = topicoTecnico;
        this.topicoFinanceiro = topicoFinanceiro;
    }

    public void enviar(Categoria categoria, ChamadoMensagem mensagem) {
        String topico = categoria == Categoria.TECNICO
                ? topicoTecnico
                : topicoFinanceiro;

        kafkaTemplate.send(topico, mensagem.id().toString(), mensagem);
    }
}
