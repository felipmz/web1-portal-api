package web1.ifs.edu.br.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "usu_usuario", schema = "portal")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usu_nr_id")
    private Integer usuNrId;

    @Column(name = "usu_tx_nome")
    private String usuTxNome;

    @Column(name = "usu_tx_login")
    private String usuTxLogin;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "usu_tx_senha")
    private String usuTxSenha;

    @Column(name = "usu_tx_status")
    private String usuTxStatus;

    @Column(name = "usu_tx_email")
    private String usuTxEmail;

    @Column(name = "usu_tx_trocarsenha")
    private String usuTxTrocarsenha;

    @Column(name = "usu_dt_cadastro")
    private LocalDateTime usuDtCadastro;

    @Column(name = "usu_tx_hash")
    private String usuTxHash;

    @Column(name = "usu_dt_hashcriado")
    private LocalDateTime usuDtHashcriado;

    @Column(name = "usu_tx_fone")
    private String usuTxFone;

    @Column(name = "usu_tx_cpf")
    private String usuTxCpf;

    @Column(name = "usu_tx_codigosms")
    private String usuTxCodigosms;

    @Column(name = "id_migracao")
    private Integer idMigracao;

    @Column(name = "usu_tx_apelido")
    private String usuTxApelido;

    @Column(name = "usu_tx_sexo")
    private String usuTxSexo;

    @Column(name = "usu_tx_token")
    private String usuTxToken;

    @Column(name = "usu_tx_plataform")
    private String usuTxPlataform;

    @Column(name = "usu_dt_nascimento")
    private LocalDate usuDtNascimento;

    @Column(name = "usu_bl_receber_notificacao")
    private Boolean usuBlReceberNotificacao;

    @Column(name = "usu_tx_login2")
    private String usuTxLogin2;

    @Column(name = "usu_tx_nacional")
    private String usuTxNacional;

    @Column(name = "usu_nr_cod_pais")
    private String usuNrCodPais;

    @PrePersist
    public void definirPadroes() {
        if (usuTxStatus == null) usuTxStatus = "A";
        if (usuTxEmail == null) usuTxEmail = " ";
        if (usuTxTrocarsenha == null) usuTxTrocarsenha = "N";
        if (usuDtCadastro == null) usuDtCadastro = LocalDateTime.now();
        if (usuTxFone == null) usuTxFone = "";
        if (usuTxSexo == null) usuTxSexo = "M";
        if (usuTxPlataform == null) usuTxPlataform = "ANDROID";
        if (usuBlReceberNotificacao == null) usuBlReceberNotificacao = true;
        if (usuTxLogin2 == null) usuTxLogin2 = "";
        if (usuTxNacional == null) usuTxNacional = "S";
        if (usuNrCodPais == null) usuNrCodPais = "55";
    }

    public Integer getUsuNrId() { return usuNrId; }
    public void setUsuNrId(Integer usuNrId) { this.usuNrId = usuNrId; }

    public String getUsuTxNome() { return usuTxNome; }
    public void setUsuTxNome(String usuTxNome) { this.usuTxNome = usuTxNome; }

    public String getUsuTxLogin() { return usuTxLogin; }
    public void setUsuTxLogin(String usuTxLogin) { this.usuTxLogin = usuTxLogin; }

    public String getUsuTxSenha() { return usuTxSenha; }
    public void setUsuTxSenha(String usuTxSenha) { this.usuTxSenha = usuTxSenha; }

    public String getUsuTxStatus() { return usuTxStatus; }
    public void setUsuTxStatus(String usuTxStatus) { this.usuTxStatus = usuTxStatus; }

    public String getUsuTxEmail() { return usuTxEmail; }
    public void setUsuTxEmail(String usuTxEmail) { this.usuTxEmail = usuTxEmail; }

    public String getUsuTxTrocarsenha() { return usuTxTrocarsenha; }
    public void setUsuTxTrocarsenha(String usuTxTrocarsenha) { this.usuTxTrocarsenha = usuTxTrocarsenha; }

    public LocalDateTime getUsuDtCadastro() { return usuDtCadastro; }
    public void setUsuDtCadastro(LocalDateTime usuDtCadastro) { this.usuDtCadastro = usuDtCadastro; }

    public String getUsuTxHash() { return usuTxHash; }
    public void setUsuTxHash(String usuTxHash) { this.usuTxHash = usuTxHash; }

    public LocalDateTime getUsuDtHashcriado() { return usuDtHashcriado; }
    public void setUsuDtHashcriado(LocalDateTime usuDtHashcriado) { this.usuDtHashcriado = usuDtHashcriado; }

    public String getUsuTxFone() { return usuTxFone; }
    public void setUsuTxFone(String usuTxFone) { this.usuTxFone = usuTxFone; }

    public String getUsuTxCpf() { return usuTxCpf; }
    public void setUsuTxCpf(String usuTxCpf) { this.usuTxCpf = usuTxCpf; }

    public String getUsuTxCodigosms() { return usuTxCodigosms; }
    public void setUsuTxCodigosms(String usuTxCodigosms) { this.usuTxCodigosms = usuTxCodigosms; }

    public Integer getIdMigracao() { return idMigracao; }
    public void setIdMigracao(Integer idMigracao) { this.idMigracao = idMigracao; }

    public String getUsuTxApelido() { return usuTxApelido; }
    public void setUsuTxApelido(String usuTxApelido) { this.usuTxApelido = usuTxApelido; }

    public String getUsuTxSexo() { return usuTxSexo; }
    public void setUsuTxSexo(String usuTxSexo) { this.usuTxSexo = usuTxSexo; }

    public String getUsuTxToken() { return usuTxToken; }
    public void setUsuTxToken(String usuTxToken) { this.usuTxToken = usuTxToken; }

    public String getUsuTxPlataform() { return usuTxPlataform; }
    public void setUsuTxPlataform(String usuTxPlataform) { this.usuTxPlataform = usuTxPlataform; }

    public LocalDate getUsuDtNascimento() { return usuDtNascimento; }
    public void setUsuDtNascimento(LocalDate usuDtNascimento) { this.usuDtNascimento = usuDtNascimento; }

    public Boolean getUsuBlReceberNotificacao() { return usuBlReceberNotificacao; }
    public void setUsuBlReceberNotificacao(Boolean usuBlReceberNotificacao) { this.usuBlReceberNotificacao = usuBlReceberNotificacao; }

    public String getUsuTxLogin2() { return usuTxLogin2; }
    public void setUsuTxLogin2(String usuTxLogin2) { this.usuTxLogin2 = usuTxLogin2; }

    public String getUsuTxNacional() { return usuTxNacional; }
    public void setUsuTxNacional(String usuTxNacional) { this.usuTxNacional = usuTxNacional; }

    public String getUsuNrCodPais() { return usuNrCodPais; }
    public void setUsuNrCodPais(String usuNrCodPais) { this.usuNrCodPais = usuNrCodPais; }
}