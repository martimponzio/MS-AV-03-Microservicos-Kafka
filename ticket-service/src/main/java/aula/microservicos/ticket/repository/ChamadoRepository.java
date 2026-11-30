package aula.microservicos.ticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import aula.microservicos.ticket.model.Chamado;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
}
