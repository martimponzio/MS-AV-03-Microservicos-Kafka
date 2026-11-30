package aula.microservicos.ticket.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aula.microservicos.ticket.dto.NovoChamadoRequest;
import aula.microservicos.ticket.model.Chamado;
import aula.microservicos.ticket.model.HistoricoChamado;
import aula.microservicos.ticket.service.ChamadoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {

    private final ChamadoService service;

    public ChamadoController(ChamadoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Chamado> abrir(
            @Valid @RequestBody NovoChamadoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.abrir(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chamado> consultar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @GetMapping
    public ResponseEntity<List<Chamado>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}/historico")
    public ResponseEntity<List<HistoricoChamado>> historico(@PathVariable Long id) {
        return ResponseEntity.ok(service.historico(id));
    }
}
