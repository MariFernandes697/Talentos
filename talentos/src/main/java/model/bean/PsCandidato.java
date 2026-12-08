
package model.bean;

public class PsCandidato {

    private int idPsCandidato;
    private Candidato candidato;
    private ProcessoSeletivo processoSeletivo;

    public int getIdPsCandidato() {
        return idPsCandidato;
    }

    public void setIdPsCandidato(int idPsCandidato) {
        this.idPsCandidato = idPsCandidato;
    }

    public Candidato getCandidato() {
        return candidato;
    }

    public void setCandidato(Candidato candidato) {
        this.candidato = candidato;
    }

    public ProcessoSeletivo getProcessoSeletivo() {
        return processoSeletivo;
    }

    public void setProcessoSeletivo(ProcessoSeletivo processoSeletivo) {
        this.processoSeletivo = processoSeletivo;
    }
}
