package aula.microservicos.financial.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import aula.microservicos.chamados.kafka.ChamadoMensagem;
import aula.microservicos.financial.model.ChamadoFinanceiro;
import aula.microservicos.financial.repository.ChamadoFinanceiroRepository;

@Service
public class ChamadoFinanceiroConsumer {

    private final ChamadoFinanceiroRepository repository;

    public ChamadoFinanceiroConsumer(ChamadoFinanceiroRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "${topic.chamado.financeiro}")
    public void consumir(ChamadoMensagem mensagem) {
        if (!repository.existsById(mensagem.id())) {
            repository.save(new ChamadoFinanceiro(
                    mensagem.id(),
                    mensagem.nomeCliente(),
                    mensagem.descricao()));
        }
    }
}
