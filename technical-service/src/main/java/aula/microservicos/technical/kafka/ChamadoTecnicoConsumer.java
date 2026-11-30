package aula.microservicos.technical.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import aula.microservicos.chamados.kafka.ChamadoMensagem;
import aula.microservicos.technical.model.ChamadoTecnico;
import aula.microservicos.technical.repository.ChamadoTecnicoRepository;

@Service
public class ChamadoTecnicoConsumer {

    private final ChamadoTecnicoRepository repository;

    public ChamadoTecnicoConsumer(ChamadoTecnicoRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "${topic.chamado.tecnico}")
    public void consumir(ChamadoMensagem mensagem) {
        if (!repository.existsById(mensagem.id())) {
            repository.save(new ChamadoTecnico(
                    mensagem.id(),
                    mensagem.nomeCliente(),
                    mensagem.descricao()));
        }
    }
}
