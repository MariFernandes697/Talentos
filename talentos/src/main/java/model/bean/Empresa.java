/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;
import java.util.Objects;
/**
 *
 * @author Marianna Fernandes
 */
public class Empresa {
    private int idEmpresa;
    private String razaoSocial;
    private String cnpj;
    private String setor;
    private String emailDeContato;
    private String telefoneDeContato;
    private String siteEmpresa;

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getEmailDeContato() {
        return emailDeContato;
    }

    public void setEmailDeContato(String emailDeContato) {
        this.emailDeContato = emailDeContato;
    }

    public String getTelefoneDeContato() {
        return telefoneDeContato;
    }

    public void setTelefoneDeContato(String telefoneDeContato) {
        this.telefoneDeContato = telefoneDeContato;
    }

    public String getSiteEmpresa() {
        return siteEmpresa;
    }

    public void setSiteEmpresa(String siteEmpresa) {
        this.siteEmpresa = siteEmpresa;
    }
        @Override
    public String toString(){
        return razaoSocial;
    }
        
    /* Os dois próximos métodos abaixo servem para poder comparar o Gênero do 
       meuFilme (na TelaFilme com os objetos de Gênero do combobox de Gênero */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Empresa empresa = (Empresa) obj;
        return this.idEmpresa == empresa.idEmpresa; // visto que id é um identificador único para o Empresa
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEmpresa); // Utiliza o mesmo campo de comparação
    }
}
