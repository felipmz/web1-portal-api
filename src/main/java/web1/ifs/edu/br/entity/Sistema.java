package web1.ifs.edu.br.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sis_sistema", schema = "portal")
public class Sistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sis_nr_id")
    private Integer sisNrId;

    @Column(name = "sis_tx_nome")
    private String sisTxNome;

    @Column(name = "sis_tx_descricao")
    private String sisTxDescricao;

    @Column(name = "sis_tx_status")
    private String sisTxStatus;


    public Integer getSisNrId() {
        return sisNrId;
    }

    public void setSisNrId(Integer sisNrId) {
        this.sisNrId = sisNrId;
    }

    public String getSisTxNome() {
        return sisTxNome;
    }

    public void setSisTxNome(String sisTxNome) {
        this.sisTxNome = sisTxNome;
    }

    public String getSisTxDescricao() {
        return sisTxDescricao;
    }

    public void setSisTxDescricao(String sisTxDescricao) {
        this.sisTxDescricao = sisTxDescricao;
    }

    public String getSisTxStatus() {
        return sisTxStatus;
    }

    public void setSisTxStatus(String sisTxStatus) {
        this.sisTxStatus = sisTxStatus;
    }
}
