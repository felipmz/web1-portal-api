package web1.ifs.edu.br.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "par_parametro", schema = "portal")
public class Parametro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "par_nr_id")
    private Long parNrId;

    @Column(name = "sis_nr_id")
    private Integer sisNrId;

    @Column(name = "par_tx_nome")
    private String parTxNome;

    @Column(name = "par_tx_valor")
    private String parTxValor;

    @Column(name = "par_tx_secreto")
    private String parTxSecreto;

    @Column(name = "par_tx_descricao")
    private String parTxDescricao;

    @PrePersist
    public void definirPadroes() {
        if (parTxDescricao == null) parTxDescricao = "";
    }

    public Long getParNrId() { return parNrId; }
    public void setParNrId(Long parNrId) { this.parNrId = parNrId; }

    public Integer getSisNrId() { return sisNrId; }
    public void setSisNrId(Integer sisNrId) { this.sisNrId = sisNrId; }

    public String getParTxNome() { return parTxNome; }
    public void setParTxNome(String parTxNome) { this.parTxNome = parTxNome; }

    public String getParTxValor() { return parTxValor; }
    public void setParTxValor(String parTxValor) { this.parTxValor = parTxValor; }

    public String getParTxSecreto() { return parTxSecreto; }
    public void setParTxSecreto(String parTxSecreto) { this.parTxSecreto = parTxSecreto; }

    public String getParTxDescricao() { return parTxDescricao; }
    public void setParTxDescricao(String parTxDescricao) { this.parTxDescricao = parTxDescricao; }
}