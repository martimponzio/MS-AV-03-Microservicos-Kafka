package aula.microservicos.ticket.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import aula.microservicos.ticket.model.HistoricoChamado;

public interface HistoricoChamadoRepository extends JpaRepository<HistoricoChamado, Long> {

    List<HistoricoChamado> findByChamadoIdOrderByDataEventoAsc(Long chamadoId);
}
