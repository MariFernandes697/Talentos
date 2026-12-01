/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Empresa;
/**
 *
 * @author Marianna Fernandes
 */
public class EmpresaDAO {
    
    public void create(Empresa e){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try{
            String query = "INSERT INTO empresa "
                            + "(razao_social, cnpj, setor, email_de_contato, telefone_de_contato, site_empresa) "
                            + "VALUES (?,?,?,?,?,?)";
        stmt = con.prepareStatement (query);

        stmt.setString(1,e.getRazaoSocial());
        stmt.setString(2,e.getCnpj());
        stmt.setString(3,e.getSetor());
        stmt.setString(4,e.getEmailDeContato());
        stmt.setString(5,e.getTelefoneDeContato());
        stmt.setString(6,e.getSiteEmpresa());
            
        stmt.executeUpdate();

        JOptionPane.showMessageDialog(null,
                    "Empresa cadastrado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao cadastrar empresa. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
}

public ArrayList<Empresa> read() {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        ArrayList<Empresa> listaEmpresas = new ArrayList<>();

        try {
            String query = "SELECT * FROM empresa";

            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {

                Empresa e = new Empresa();

                e.setIdEmpresa(rs.getInt("id_empresa"));
                e.setRazaoSocial(rs.getString("razao_social"));
                e.setCnpj(rs.getString("cnpj"));
                e.setSetor(rs.getString("setor"));
                e.setEmailDeContato(rs.getString("email_de_contato"));
                e.setTelefoneDeContato(rs.getString("telefone_de_contato"));
                e.setSiteEmpresa(rs.getString("site_empresa"));
             

                listaEmpresas.add(e);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao consultar empresas. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return listaEmpresas;
    }

     // BUSCAR CANDIDATO PELO ID
    public Empresa read(int id) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM empresa "
                    + "WHERE id_empresa = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {

                Empresa e = new Empresa();

                e.setIdEmpresa(rs.getInt("id_empresa"));
                e.setRazaoSocial(rs.getString("razao_social"));
                e.setCnpj(rs.getString("cnpj"));
                e.setSetor(rs.getString("setor"));
                e.setEmailDeContato(rs.getString("email_de_contato"));
                e.setTelefoneDeContato(rs.getString("telefone_de_contato"));
                e.setSiteEmpresa(rs.getString("site_empresa"));

                return e;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao consultar empresa. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }
    
    public void update(Empresa e) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE empresa SET "
                    + "razao_social = ?, cnpj = ?, setor = ?, email_de_contato = ?, "
                    + "telefone_de_contato = ?, site_empresa = ? "
                    + "WHERE id_empresa = ?";

            stmt = con.prepareStatement(query);

            stmt.setString(1, e.getRazaoSocial());
            stmt.setString(2, e.getCnpj());
            stmt.setString(3, e.getSetor());
            stmt.setString(4, e.getEmailDeContato());
            stmt.setString(5, e.getTelefoneDeContato());
            stmt.setString(6, e.getSiteEmpresa());
            stmt.setInt(7, e.getIdEmpresa());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Empresa atualizado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao atualizar empresa. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // EXCLUIR CANDIDATO
    public void destroy(Empresa e) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM empresa "
                    + "WHERE id_empresa = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, e.getIdEmpresa());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Empresa excluída com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao excluir empresa. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
