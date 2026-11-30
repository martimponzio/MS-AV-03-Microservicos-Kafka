package aula.microservicos.financial.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import aula.microservicos.financial.model.ChamadoFinanceiro;

public interface ChamadoFinanceiroRepository extends JpaRepository<ChamadoFinanceiro, Long> {
}
