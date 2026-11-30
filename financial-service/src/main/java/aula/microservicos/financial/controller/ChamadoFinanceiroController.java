package aula.microservicos.financial.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aula.microservicos.financial.dto.AtualizaFinanceiroRequest;
import aula.microservicos.financial.model.ChamadoFinanceiro;
import aula.microservicos.financial.service.ChamadoFinanceiroService;

@RestController
@RequestMapping("/api/chamados/financeiro")
public class ChamadoFinanceiroController {

    private final ChamadoFinanceiroService service;

    public ChamadoFinanceiroController(ChamadoFinanceiroService service) {
        this.service = service;
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChamadoFinanceiro> atualizar(
            @PathVariable Long id,
            @RequestBody AtualizaFinanceiroRequest request) {
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChamadoFinanceiro> consultar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @GetMapping
    public ResponseEntity<List<ChamadoFinanceiro>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}
