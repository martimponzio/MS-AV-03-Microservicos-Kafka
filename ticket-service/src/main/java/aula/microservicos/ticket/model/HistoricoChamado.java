package aula.microservicos.ticket.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "historico_chamado")
public class HistoricoChamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long chamadoId;
    private String evento;
    private LocalDateTime dataEvento;

    public HistoricoChamado() {
    }

    public HistoricoChamado(Long chamadoId, String evento, LocalDateTime dataEvento) {
        this.chamadoId = chamadoId;
        this.evento = evento;
        this.dataEvento = dataEvento;
    }

    public Long getId() {
        return id;
    }

    public Long getChamadoId() {
        return chamadoId;
    }

    public String getEvento() {
        return evento;
    }

    public LocalDateTime getDataEvento() {
        return dataEvento;
    }
}
