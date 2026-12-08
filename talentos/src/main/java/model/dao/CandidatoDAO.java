
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Candidato;

public class CandidatoDAO {

    // CADASTRAR CANDIDATO
    public void create(Candidato c) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO candidato "
                    + "(nome, cpf, email, telefone, data_nascimento, endereco, curriculo) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            stmt = con.prepareStatement(query);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpf());
            stmt.setString(3, c.getEmail());
            stmt.setString(4, c.getTelefone());

            if (c.getDataNascimento() != null) {
                stmt.setDate(5, new java.sql.Date(
                        c.getDataNascimento().getTime()));
            } else {
                stmt.setNull(5, java.sql.Types.DATE);
            }

            stmt.setString(6, c.getEndereco());
            stmt.setString(7, c.getCurriculo());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Candidato cadastrado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao cadastrar candidato. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // LISTAR TODOS OS CANDIDATOS
    public ArrayList<Candidato> read() {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        ArrayList<Candidato> listaCandidatos = new ArrayList<>();

        try {
            String query = "SELECT * FROM candidato";

            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {

                Candidato c = new Candidato();

                c.setIdCandidato(rs.getInt("id_candidato"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setEmail(rs.getString("email"));
                c.setTelefone(rs.getString("telefone"));
                c.setDataNascimento(rs.getDate("data_nascimento"));
                c.setEndereco(rs.getString("endereco"));
                c.setCurriculo(rs.getString("curriculo"));

                listaCandidatos.add(c);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao consultar candidatos. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return listaCandidatos;
    }

    // BUSCAR CANDIDATO PELO ID
    public Candidato read(int id) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM candidato "
                    + "WHERE id_candidato = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {

                Candidato c = new Candidato();

                c.setIdCandidato(rs.getInt("id_candidato"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setEmail(rs.getString("email"));
                c.setTelefone(rs.getString("telefone"));
                c.setDataNascimento(rs.getDate("data_nascimento"));
                c.setEndereco(rs.getString("endereco"));
                c.setCurriculo(rs.getString("curriculo"));

                return c;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao consultar candidato. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    // ATUALIZAR CANDIDATO
    public void update(Candidato c) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE candidato SET "
                    + "nome = ?, cpf = ?, email = ?, telefone = ?, "
                    + "data_nascimento = ?, endereco = ?, curriculo = ? "
                    + "WHERE id_candidato = ?";

            stmt = con.prepareStatement(query);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpf());
            stmt.setString(3, c.getEmail());
            stmt.setString(4, c.getTelefone());

            if (c.getDataNascimento() != null) {
                stmt.setDate(5, new java.sql.Date(
                        c.getDataNascimento().getTime()));
            } else {
                stmt.setNull(5, java.sql.Types.DATE);
            }

            stmt.setString(6, c.getEndereco());
            stmt.setString(7, c.getCurriculo());
            stmt.setInt(8, c.getIdCandidato());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Candidato atualizado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao atualizar candidato. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // EXCLUIR CANDIDATO
    public void destroy(Candidato c) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM candidato "
                    + "WHERE id_candidato = ?";

            stmt = con.prepareStatement(query);
            stmt.setInt(1, c.getIdCandidato());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Candidato excluído com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Falha ao excluir candidato. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
