
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.PsCandidato;

public class PsCandidatoDAO {

    public boolean create(PsCandidato pc) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO ps_candidato "
                    + "(id_candidato, id_processo_seletivo) "
                    + "VALUES (?, ?)";

            stmt = con.prepareStatement(query);

            stmt.setInt(1, pc.getCandidato().getIdCandidato());
            stmt.setInt(2, pc.getProcessoSeletivo().getIdProcessoSeletivo());

            stmt.executeUpdate();

            return true;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao realizar candidatura. Erro: " + ex.getMessage());
            return false;

        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    public boolean existeCandidatura(int idCandidato, int idProcesso) {

    Connection con = Conexao.getConexao();
    PreparedStatement stmt = null;
    ResultSet rs = null;

    try {
        String query = "SELECT id_ps_candidato FROM ps_candidato "
                + "WHERE id_candidato = ? AND id_processo_seletivo = ?";

        stmt = con.prepareStatement(query);
        stmt.setInt(1, idCandidato);
        stmt.setInt(2, idProcesso);

        rs = stmt.executeQuery();

        return rs.next();

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,
                "Falha ao verificar candidatura. Erro: " + ex.getMessage());
        return false;

    } finally {
        Conexao.fecharConexao(con, stmt, rs);
    }
}

    public ArrayList<PsCandidato> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<PsCandidato> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM ps_candidato";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                PsCandidato pc = new PsCandidato();

                pc.setIdPsCandidato(rs.getInt("id_ps_candidato"));

                CandidatoDAO candidatoDAO = new CandidatoDAO();
                pc.setCandidato(
                        candidatoDAO.read(rs.getInt("id_candidato")));

                ProcessoSeletivoDAO processoDAO = new ProcessoSeletivoDAO();
                pc.setProcessoSeletivo(
                        processoDAO.read(rs.getInt("id_processo_seletivo")));

                lista.add(pc);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao consultar associações. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    public void update(PsCandidato pc) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE ps_candidato SET "
                    + "id_candidato = ?, id_processo_seletivo = ? "
                    + "WHERE id_ps_candidato = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, pc.getCandidato().getIdCandidato());
            stmt.setInt(2, pc.getProcessoSeletivo().getIdProcessoSeletivo());
            stmt.setInt(3, pc.getIdPsCandidato());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Associação atualizada com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao atualizar associação. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(PsCandidato pc) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM ps_candidato "
                    + "WHERE id_ps_candidato = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, pc.getIdPsCandidato());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Associação excluída com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao excluir associação. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
