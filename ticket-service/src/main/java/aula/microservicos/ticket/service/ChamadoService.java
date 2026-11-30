package aula.microservicos.ticket.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import aula.microservicos.chamados.kafka.ChamadoMensagem;
import aula.microservicos.ticket.dto.NovoChamadoRequest;
import aula.microservicos.ticket.kafka.ChamadoProducer;
import aula.microservicos.ticket.model.Categoria;
import aula.microservicos.ticket.model.Chamado;
import aula.microservicos.ticket.model.HistoricoChamado;
import aula.microservicos.ticket.model.StatusChamado;
import aula.microservicos.ticket.repository.ChamadoRepository;
import aula.microservicos.ticket.repository.HistoricoChamadoRepository;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final HistoricoChamadoRepository historicoRepository;
    private final ChamadoProducer producer;

    public ChamadoService(
            ChamadoRepository chamadoRepository,
            HistoricoChamadoRepository historicoRepository,
            ChamadoProducer producer) {
        this.chamadoRepository = chamadoRepository;
        this.historicoRepository = historicoRepository;
        this.producer = producer;
    }

    public Chamado abrir(NovoChamadoRequest request) {
        Chamado chamado = new Chamado();
        chamado.setNomeCliente(request.nomeCliente());
        chamado.setEmail(request.email());
        chamado.setTelefone(request.telefone());
        chamado.setCategoria(request.categoria());
        chamado.setDescricao(request.descricao());
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());

        chamado = chamadoRepository.save(chamado);

        historicoRepository.save(new HistoricoChamado(
                chamado.getId(),
                "ABERTO",
                LocalDateTime.now()));

        producer.enviar(
                chamado.getCategoria(),
                new ChamadoMensagem(
                        chamado.getId(),
                        chamado.getNomeCliente(),
                        chamado.getDescricao()));

        String destino = chamado.getCategoria() == Categoria.TECNICO
                ? "ENCAMINHADO_TECNICO"
                : "ENCAMINHADO_FINANCEIRO";

        historicoRepository.save(new HistoricoChamado(
                chamado.getId(),
                destino,
                LocalDateTime.now()));

        return chamado;
    }

    public Chamado buscar(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Chamado não localizado"));
    }

    public List<Chamado> listar() {
        return chamadoRepository.findAll();
    }

    public List<HistoricoChamado> historico(Long id) {
        buscar(id);
        return historicoRepository.findByChamadoIdOrderByDataEventoAsc(id);
    }
}
