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

    public void create(ProcessoSeletivo p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "INSERT INTO processo_seletivo "
                    + "(data_inscricao, status, id_vaga, id_candidato) "
                    + "VALUES (NOW(), ?, ?, ?)";

            stmt = con.prepareStatement(query);
            stmt.setString(1, p.getStatus());
            stmt.setInt(2, p.getVaga().getIdVaga());
            stmt.setInt(3, p.getCandidato().getIdCandidato());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Inscrição realizada com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar inscrição. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<ProcessoSeletivo> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<ProcessoSeletivo> lista = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM processo_seletivo");
            rs = stmt.executeQuery();

            while (rs.next()) {
                ProcessoSeletivo p = new ProcessoSeletivo();
                p.setIdProcessoSeletivo(rs.getInt("id_processo_seletivo"));
                p.setDataInscricao(rs.getTimestamp("data_inscricao"));
                p.setStatus(rs.getString("status"));

                VagaDAO daoVaga = new VagaDAO();
                p.setVaga(daoVaga.read(rs.getInt("id_vaga")));

                CandidatoDAO daoCandidato = new CandidatoDAO();
                p.setCandidato(daoCandidato.read(rs.getInt("id_candidato")));

                lista.add(p);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar inscrições. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return lista;
    }

    public ProcessoSeletivo read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = con.prepareStatement("SELECT * FROM processo_seletivo WHERE id_processo_seletivo = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                ProcessoSeletivo p = new ProcessoSeletivo();
                p.setIdProcessoSeletivo(rs.getInt("id_processo_seletivo"));
                p.setDataInscricao(rs.getTimestamp("data_inscricao"));
                p.setStatus(rs.getString("status"));

                VagaDAO daoVaga = new VagaDAO();
                p.setVaga(daoVaga.read(rs.getInt("id_vaga")));

                CandidatoDAO daoCandidato = new CandidatoDAO();
                p.setCandidato(daoCandidato.read(rs.getInt("id_candidato")));

                return p;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar inscrição. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

    public void update(ProcessoSeletivo p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "UPDATE processo_seletivo SET status = ?, id_vaga = ?, id_candidato = ? "
                    + "WHERE id_processo_seletivo = ?";

            stmt = con.prepareStatement(query);
            stmt.setString(1, p.getStatus());
            stmt.setInt(2, p.getVaga().getIdVaga());
            stmt.setInt(3, p.getCandidato().getIdCandidato());
            stmt.setInt(4, p.getIdProcessoSeletivo());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Inscrição atualizada com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar inscrição. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(ProcessoSeletivo p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            stmt = con.prepareStatement("DELETE FROM processo_seletivo WHERE id_processo_seletivo = ?");
            stmt.setInt(1, p.getIdProcessoSeletivo());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Inscrição excluída com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir inscrição. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}