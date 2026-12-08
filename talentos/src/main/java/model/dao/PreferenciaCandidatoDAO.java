package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.PreferenciaCandidato;

public class PreferenciaCandidatoDAO {

    public void create(PreferenciaCandidato p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "INSERT INTO preferencia_candidato "
                    + "(modalidade, setor, tipo_contrato, localidade, id_candidato) "
                    + "VALUES (?, ?, ?, ?, ?)";

            stmt = con.prepareStatement(query);
            stmt.setString(1, p.getModalidade());
            stmt.setString(2, p.getSetor());
            stmt.setString(3, p.getTipo_contrato());
            stmt.setString(4, p.getLocalidade());
            stmt.setInt(5, p.getCandidato().getIdCandidato());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Preferência cadastrada com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar preferência. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<PreferenciaCandidato> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<PreferenciaCandidato> lista = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM preferencia_candidato");
            rs = stmt.executeQuery();

            while (rs.next()) {
                PreferenciaCandidato p = new PreferenciaCandidato();
                p.setId_preferencia_candidato(rs.getInt("id_preferencia_candidato"));
                p.setModalidade(rs.getString("modalidade"));
                p.setSetor(rs.getString("setor"));
                p.setTipo_contrato(rs.getString("tipo_contrato"));
                p.setLocalidade(rs.getString("localidade"));

                CandidatoDAO daoCandidato = new CandidatoDAO();
                p.setCandidato(daoCandidato.read(rs.getInt("id_candidato")));

                lista.add(p);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar preferências. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return lista;
    }
    public ArrayList<PreferenciaCandidato> readByCandidato(int idCandidato) {

    Connection con = Conexao.getConexao();
    PreparedStatement stmt = null;
    ResultSet rs = null;

    ArrayList<PreferenciaCandidato> lista = new ArrayList<>();

    try {
        String query = "SELECT * FROM preferencia_candidato "
                + "WHERE id_candidato = ?";

        stmt = con.prepareStatement(query);
        stmt.setInt(1, idCandidato);

        rs = stmt.executeQuery();

        while (rs.next()) {

            PreferenciaCandidato p = new PreferenciaCandidato();

            p.setId_preferencia_candidato(
                    rs.getInt("id_preferencia_candidato"));

            p.setModalidade(rs.getString("modalidade"));
            p.setSetor(rs.getString("setor"));
            p.setTipo_contrato(rs.getString("tipo_contrato"));
            p.setLocalidade(rs.getString("localidade"));

            CandidatoDAO daoCandidato = new CandidatoDAO();

            p.setCandidato(
                    daoCandidato.read(rs.getInt("id_candidato")));

            lista.add(p);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,
                "Falha ao consultar preferências. Erro: " + ex.getMessage());

    } finally {
        Conexao.fecharConexao(con, stmt, rs);
    }

    return lista;
}

    public PreferenciaCandidato read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = con.prepareStatement("SELECT * FROM preferencia_candidato WHERE id_preferencia_candidato = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                PreferenciaCandidato p = new PreferenciaCandidato();
                p.setId_preferencia_candidato(rs.getInt("id_preferencia_candidato"));
                p.setModalidade(rs.getString("modalidade"));
                p.setSetor(rs.getString("setor"));
                p.setTipo_contrato(rs.getString("tipo_contrato"));
                p.setLocalidade(rs.getString("localidade"));

                CandidatoDAO daoCandidato = new CandidatoDAO();
                p.setCandidato(daoCandidato.read(rs.getInt("id_candidato")));

                return p;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar preferência. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

    public void update(PreferenciaCandidato p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "UPDATE preferencia_candidato SET "
                    + "modalidade = ?, setor = ?, tipo_contrato = ?, localidade = ?, id_candidato = ? "
                    + "WHERE id_preferencia_candidato = ?";

            stmt = con.prepareStatement(query);
            stmt.setString(1, p.getModalidade());
            stmt.setString(2, p.getSetor());
            stmt.setString(3, p.getTipo_contrato());
            stmt.setString(4, p.getLocalidade());
            stmt.setInt(5, p.getCandidato().getIdCandidato());
            stmt.setInt(6, p.getId_preferencia_candidato());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Preferência atualizada com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar preferência. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(PreferenciaCandidato p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            stmt = con.prepareStatement("DELETE FROM preferencia_candidato WHERE id_preferencia_candidato = ?");
            stmt.setInt(1, p.getId_preferencia_candidato());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Preferência excluída com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir preferência. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}