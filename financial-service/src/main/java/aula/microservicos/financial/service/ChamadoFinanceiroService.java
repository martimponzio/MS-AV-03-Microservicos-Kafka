package aula.microservicos.financial.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import aula.microservicos.financial.dto.AtualizaFinanceiroRequest;
import aula.microservicos.financial.model.ChamadoFinanceiro;
import aula.microservicos.financial.repository.ChamadoFinanceiroRepository;

@Service
public class ChamadoFinanceiroService {

    private final ChamadoFinanceiroRepository repository;

    public ChamadoFinanceiroService(ChamadoFinanceiroRepository repository) {
        this.repository = repository;
    }

    public ChamadoFinanceiro buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Chamado financeiro não localizado"));
    }

    public List<ChamadoFinanceiro> listar() {
        return repository.findAll();
    }

    public ChamadoFinanceiro atualizar(Long id, AtualizaFinanceiroRequest request) {
        ChamadoFinanceiro chamado = buscar(id);

        if (request.numeroFatura() != null) {
            chamado.setNumeroFatura(request.numeroFatura());
        }
        if (request.valorFatura() != null) {
            chamado.setValorFatura(request.valorFatura());
        }
        if (request.dataVencimento() != null) {
            chamado.setDataVencimento(request.dataVencimento());
        }
        if (request.dataPagamento() != null) {
            chamado.setDataPagamento(request.dataPagamento());
        }
        if (request.formaPagamento() != null) {
            chamado.setFormaPagamento(request.formaPagamento());
        }

        return repository.save(chamado);
    }
}
