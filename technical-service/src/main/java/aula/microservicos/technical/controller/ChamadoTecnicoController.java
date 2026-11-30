package aula.microservicos.technical.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aula.microservicos.technical.dto.AtualizaTecnicoRequest;
import aula.microservicos.technical.model.ChamadoTecnico;
import aula.microservicos.technical.service.ChamadoTecnicoService;

@RestController
@RequestMapping("/api/chamados/tecnico")
public class ChamadoTecnicoController {

    private final ChamadoTecnicoService service;

    public ChamadoTecnicoController(ChamadoTecnicoService service) {
        this.service = service;
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChamadoTecnico> atualizar(
            @PathVariable Long id,
            @RequestBody AtualizaTecnicoRequest request) {
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChamadoTecnico> consultar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @GetMapping
    public ResponseEntity<List<ChamadoTecnico>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}
