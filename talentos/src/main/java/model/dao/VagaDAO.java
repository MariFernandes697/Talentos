package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Empresa;
import model.bean.Vaga;

public class VagaDAO {

    public void create(Vaga v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "INSERT INTO vaga "
                    + "(titulo, descricao, requisitos, salario, modalidade, tipo_contrato, localidade, status, id_empresa) "
                    + "VALUES (?,?,?,?,?,?,?,?,?)";

            stmt = con.prepareStatement(query);
            stmt.setString(1, v.getTitulo());
            stmt.setString(2, v.getDescricao());
            stmt.setString(3, v.getRequisitos());
            stmt.setDouble(4, v.getSalario());
            stmt.setString(5, v.getModalidade());
            stmt.setString(6, v.getTipoContrato());
            stmt.setString(7, v.getLocalidade());
            stmt.setString(8, v.getStatus());
            stmt.setInt(9, v.getEmpresa().getIdEmpresa());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Vaga cadastrada com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Não foi possível cadastrar a vaga: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Vaga> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Vaga> lista = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM vaga");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Vaga v = new Vaga();
                v.setIdVaga(rs.getInt("id_vaga"));
                v.setTitulo(rs.getString("titulo"));
                v.setDescricao(rs.getString("descricao"));
                v.setRequisitos(rs.getString("requisitos"));
                v.setSalario(rs.getDouble("salario"));
                v.setModalidade(rs.getString("modalidade"));
                v.setTipoContrato(rs.getString("tipo_contrato"));
                v.setLocalidade(rs.getString("localidade"));
                v.setStatus(rs.getString("status"));

                EmpresaDAO daoEmpresa = new EmpresaDAO();
                v.setEmpresa(daoEmpresa.read(rs.getInt("id_empresa")));

                lista.add(v);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Não foi possível consultar as vagas: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return lista;
    }

    public Vaga read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = con.prepareStatement("SELECT * FROM vaga WHERE id_vaga = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                Vaga v = new Vaga();
                v.setIdVaga(rs.getInt("id_vaga"));
                v.setTitulo(rs.getString("titulo"));
                v.setDescricao(rs.getString("descricao"));
                v.setRequisitos(rs.getString("requisitos"));
                v.setSalario(rs.getDouble("salario"));
                v.setModalidade(rs.getString("modalidade"));
                v.setTipoContrato(rs.getString("tipo_contrato"));
                v.setLocalidade(rs.getString("localidade"));
                v.setStatus(rs.getString("status"));

                EmpresaDAO daoEmpresa = new EmpresaDAO();
                v.setEmpresa(daoEmpresa.read(rs.getInt("id_empresa")));

                return v;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar vaga: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

    public void update(Vaga v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "UPDATE vaga SET titulo = ?, descricao = ?, requisitos = ?, salario = ?, "
                    + "modalidade = ?, tipo_contrato = ?, localidade = ?, status = ?, id_empresa = ? "
                    + "WHERE id_vaga = ?";

            stmt = con.prepareStatement(query);
            stmt.setString(1, v.getTitulo());
            stmt.setString(2, v.getDescricao());
            stmt.setString(3, v.getRequisitos());
            stmt.setDouble(4, v.getSalario());
            stmt.setString(5, v.getModalidade());
            stmt.setString(6, v.getTipoContrato());
            stmt.setString(7, v.getLocalidade());
            stmt.setString(8, v.getStatus());
            stmt.setInt(9, v.getEmpresa().getIdEmpresa());
            stmt.setInt(10, v.getIdVaga());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Vaga atualizada com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar vaga: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Vaga v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            stmt = con.prepareStatement("DELETE FROM vaga WHERE id_vaga = ?");
            stmt.setInt(1, v.getIdVaga());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Vaga excluída com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir vaga: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}