package web1.ifs.edu.br.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "met_metodo", schema = "portal")
public class Metodo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "met_nr_id")
    private Integer metNrId;

    @Column(name = "ope_nr_id")
    private Integer opeNrId;

    @Column(name = "sis_nr_id")
    private Integer sisNrId;

    @Column(name = "met_tx_metodo")
    private String metTxMetodo;

    @Column(name = "met_tx_status")
    private String metTxStatus;

    @Column(name = "met_tx_descricao")
    private String metTxDescricao;

    @PrePersist
    public void definirPadroes() {
        if (metTxStatus == null) metTxStatus = "A";
    }

    public Integer getMetNrId() { return metNrId; }
    public void setMetNrId(Integer metNrId) { this.metNrId = metNrId; }

    public Integer getOpeNrId() { return opeNrId; }
    public void setOpeNrId(Integer opeNrId) { this.opeNrId = opeNrId; }

    public Integer getSisNrId() { return sisNrId; }
    public void setSisNrId(Integer sisNrId) { this.sisNrId = sisNrId; }

    public String getMetTxMetodo() { return metTxMetodo; }
    public void setMetTxMetodo(String metTxMetodo) { this.metTxMetodo = metTxMetodo; }

    public String getMetTxStatus() { return metTxStatus; }
    public void setMetTxStatus(String metTxStatus) { this.metTxStatus = metTxStatus; }

    public String getMetTxDescricao() { return metTxDescricao; }
    public void setMetTxDescricao(String metTxDescricao) { this.metTxDescricao = metTxDescricao; }
}