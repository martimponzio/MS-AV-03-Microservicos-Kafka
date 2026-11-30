package aula.microservicos.technical.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "chamados_tecnicos")
public class ChamadoTecnico {

    @Id
    private Long id;

    private String nomeCliente;

    @Column(length = 1500)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private TipoConexao tipoConexao;

    private Integer velocidadeContratada;
    private Integer velocidadeInformada;
    private Boolean possuiSinal;
    private String enderecoInstalacao;
    private Boolean necessitaVisita;

    public ChamadoTecnico() {
    }

    public ChamadoTecnico(Long id, String nomeCliente, String descricao) {
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoConexao getTipoConexao() {
        return tipoConexao;
    }

    public void setTipoConexao(TipoConexao tipoConexao) {
        this.tipoConexao = tipoConexao;
    }

    public Integer getVelocidadeContratada() {
        return velocidadeContratada;
    }

    public void setVelocidadeContratada(Integer velocidadeContratada) {
        this.velocidadeContratada = velocidadeContratada;
    }

    public Integer getVelocidadeInformada() {
        return velocidadeInformada;
    }

    public void setVelocidadeInformada(Integer velocidadeInformada) {
        this.velocidadeInformada = velocidadeInformada;
    }

    public Boolean getPossuiSinal() {
        return possuiSinal;
    }

    public void setPossuiSinal(Boolean possuiSinal) {
        this.possuiSinal = possuiSinal;
    }

    public String getEnderecoInstalacao() {
        return enderecoInstalacao;
    }

    public void setEnderecoInstalacao(String enderecoInstalacao) {
        this.enderecoInstalacao = enderecoInstalacao;
    }

    public Boolean getNecessitaVisita() {
        return necessitaVisita;
    }

    public void setNecessitaVisita(Boolean necessitaVisita) {
        this.necessitaVisita = necessitaVisita;
    }
}
