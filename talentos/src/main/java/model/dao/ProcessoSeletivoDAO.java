
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.ProcessoSeletivo;

public class ProcessoSeletivoDAO {
    public ArrayList<ProcessoSeletivo> readAbertos() {

    Connection con = Conexao.getConexao();
    PreparedStatement stmt = null;
    ResultSet rs = null;

    ArrayList<ProcessoSeletivo> lista = new ArrayList<>();

    try {
        String query = "SELECT * FROM processo_seletivo WHERE status = ?";

        stmt = con.prepareStatement(query);
        stmt.setString(1, "Aberto");

        rs = stmt.executeQuery();

        while (rs.next()) {

            ProcessoSeletivo p = new ProcessoSeletivo();

            p.setIdProcessoSeletivo(rs.getInt("id_processo_seletivo"));
            p.setDataInscricao(rs.getTimestamp("data_inscricao"));
            p.setStatus(rs.getString("status"));

            VagaDAO daoVaga = new VagaDAO();
            p.setVaga(daoVaga.read(rs.getInt("id_vaga")));

            lista.add(p);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,
                "Falha ao consultar processos abertos. Erro: " + ex.getMessage());
    } finally {
        Conexao.fecharConexao(con, stmt, rs);
    }

    return lista;
}
    // CADASTRAR PROCESSO SELETIVO
    public void create(ProcessoSeletivo p) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO processo_seletivo "
                    + "(data_inscricao, status, id_vaga) "
                    + "VALUES (NOW(), ?, ?)";

            stmt = con.prepareStatement(query);

            stmt.setString(1, p.getStatus());
            stmt.setInt(2, p.getVaga().getIdVaga());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Processo seletivo cadastrado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao cadastrar processo seletivo. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    // LISTAR TODOS OS PROCESSOS SELETIVOS
    public ArrayList<ProcessoSeletivo> read() {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        ArrayList<ProcessoSeletivo> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM processo_seletivo";

            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {

                ProcessoSeletivo p = new ProcessoSeletivo();

                p.setIdProcessoSeletivo(rs.getInt("id_processo_seletivo"));
                p.setDataInscricao(rs.getTimestamp("data_inscricao"));
                p.setStatus(rs.getString("status"));

                VagaDAO daoVaga = new VagaDAO();
                p.setVaga(daoVaga.read(rs.getInt("id_vaga")));

                lista.add(p);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao consultar processos seletivos. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    // BUSCAR PROCESSO SELETIVO PELO ID
    public ProcessoSeletivo read(int id) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM processo_seletivo "
                    + "WHERE id_processo_seletivo = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {

                ProcessoSeletivo p = new ProcessoSeletivo();

                p.setIdProcessoSeletivo(rs.getInt("id_processo_seletivo"));
                p.setDataInscricao(rs.getTimestamp("data_inscricao"));
                p.setStatus(rs.getString("status"));

                VagaDAO daoVaga = new VagaDAO();
                p.setVaga(daoVaga.read(rs.getInt("id_vaga")));

                return p;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao consultar processo seletivo. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    // ATUALIZAR PROCESSO SELETIVO
    public void update(ProcessoSeletivo p) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE processo_seletivo SET "
                    + "status = ?, id_vaga = ? "
                    + "WHERE id_processo_seletivo = ?";

            stmt = con.prepareStatement(query);

            stmt.setString(1, p.getStatus());
            stmt.setInt(2, p.getVaga().getIdVaga());
            stmt.setInt(3, p.getIdProcessoSeletivo());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Processo seletivo atualizado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao atualizar processo seletivo. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // EXCLUIR PROCESSO SELETIVO
    public void destroy(ProcessoSeletivo p) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM processo_seletivo "
                    + "WHERE id_processo_seletivo = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, p.getIdProcessoSeletivo());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Processo seletivo excluído com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao excluir processo seletivo. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
