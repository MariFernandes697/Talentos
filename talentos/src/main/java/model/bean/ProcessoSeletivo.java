package model.bean;

import java.util.Date;

public class ProcessoSeletivo {

    private int idProcessoSeletivo;
    private Date dataInscricao;
    private String status;
    private Vaga vaga;

    public int getIdProcessoSeletivo() {
        return idProcessoSeletivo;
    }

    public void setIdProcessoSeletivo(int idProcessoSeletivo) {
        this.idProcessoSeletivo = idProcessoSeletivo;
    }

    public Date getDataInscricao() {
        return dataInscricao;
    }

    public void setDataInscricao(Date dataInscricao) {
        this.dataInscricao = dataInscricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Vaga getVaga() {
        return vaga;
    }

    public void setVaga(Vaga vaga) {
        this.vaga = vaga;
    }
}