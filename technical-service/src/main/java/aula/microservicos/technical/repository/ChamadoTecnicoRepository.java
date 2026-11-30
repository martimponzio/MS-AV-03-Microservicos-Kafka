package aula.microservicos.technical.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import aula.microservicos.technical.model.ChamadoTecnico;

public interface ChamadoTecnicoRepository extends JpaRepository<ChamadoTecnico, Long> {
}
