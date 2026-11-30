package web1.ifs.edu.br.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "men_menu", schema = "portal")
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "men_nr_id")
    private Integer menNrId;

    @Column(name = "supermenu_nr_id")
    private Integer supermenuNrId;

    @Column(name = "men_tx_status")
    private String menTxStatus;

    @Column(name = "men_tx_nome")
    private String menTxNome;

    @Column(name = "men_nr_ordem")
    private Integer menNrOrdem;

    @Column(name = "men_tx_url")
    private String menTxUrl;

    @Column(name = "men_tx_acao")
    private String menTxAcao;

    @Column(name = "sis_nr_id")
    private Integer sisNrId;

    @Column(name = "men_tx_icone")
    private String menTxIcone;

    @Column(name = "men_tx_tipo")
    private String menTxTipo;

    public Integer getMenNrId() { return menNrId; }
    public void setMenNrId(Integer menNrId) { this.menNrId = menNrId; }

    public Integer getSupermenuNrId() { return supermenuNrId; }
    public void setSupermenuNrId(Integer supermenuNrId) { this.supermenuNrId = supermenuNrId; }

    public String getMenTxStatus() { return menTxStatus; }
    public void setMenTxStatus(String menTxStatus) { this.menTxStatus = menTxStatus; }

    public String getMenTxNome() { return menTxNome; }
    public void setMenTxNome(String menTxNome) { this.menTxNome = menTxNome; }

    public Integer getMenNrOrdem() { return menNrOrdem; }
    public void setMenNrOrdem(Integer menNrOrdem) { this.menNrOrdem = menNrOrdem; }

    public String getMenTxUrl() { return menTxUrl; }
    public void setMenTxUrl(String menTxUrl) { this.menTxUrl = menTxUrl; }

    public String getMenTxAcao() { return menTxAcao; }
    public void setMenTxAcao(String menTxAcao) { this.menTxAcao = menTxAcao; }

    public Integer getSisNrId() { return sisNrId; }
    public void setSisNrId(Integer sisNrId) { this.sisNrId = sisNrId; }

    public String getMenTxIcone() { return menTxIcone; }
    public void setMenTxIcone(String menTxIcone) { this.menTxIcone = menTxIcone; }

    public String getMenTxTipo() { return menTxTipo; }
    public void setMenTxTipo(String menTxTipo) { this.menTxTipo = menTxTipo; }
}