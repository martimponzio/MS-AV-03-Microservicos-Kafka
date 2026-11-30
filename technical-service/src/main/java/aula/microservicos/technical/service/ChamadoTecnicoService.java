package aula.microservicos.technical.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import aula.microservicos.technical.dto.AtualizaTecnicoRequest;
import aula.microservicos.technical.model.ChamadoTecnico;
import aula.microservicos.technical.repository.ChamadoTecnicoRepository;

@Service
public class ChamadoTecnicoService {

    private final ChamadoTecnicoRepository repository;

    public ChamadoTecnicoService(ChamadoTecnicoRepository repository) {
        this.repository = repository;
    }

    public ChamadoTecnico buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Chamado técnico não localizado"));
    }

    public List<ChamadoTecnico> listar() {
        return repository.findAll();
    }

    public ChamadoTecnico atualizar(Long id, AtualizaTecnicoRequest request) {
        ChamadoTecnico chamado = buscar(id);

        if (request.tipoConexao() != null) {
            chamado.setTipoConexao(request.tipoConexao());
        }
        if (request.velocidadeContratada() != null) {
            chamado.setVelocidadeContratada(request.velocidadeContratada());
        }
        if (request.velocidadeInformada() != null) {
            chamado.setVelocidadeInformada(request.velocidadeInformada());
        }
        if (request.possuiSinal() != null) {
            chamado.setPossuiSinal(request.possuiSinal());
        }
        if (request.enderecoInstalacao() != null) {
            chamado.setEnderecoInstalacao(request.enderecoInstalacao());
        }
        if (request.necessitaVisita() != null) {
            chamado.setNecessitaVisita(request.necessitaVisita());
        }

        return repository.save(chamado);
    }
}
