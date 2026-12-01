
package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexao {

    private static final String URL =
    "jdbc:mysql://localhost:3305/bd_talentos";

    private static final String USUARIO = "root";
    private static final String SENHA = "";

    private static final Logger LOGGER =
            Logger.getLogger(Conexao.class.getName());

    public static Connection getConexao() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Erro ao conectar ao MySQL", ex);
            throw new RuntimeException(
                    "Não foi possível conectar ao banco de dados.", ex
            );
        }
    }

    public static void fecharConexao(Connection con) {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.WARNING, "Erro ao fechar conexão", ex);
        }
    }

    public static void fecharConexao(
            Connection con, PreparedStatement stmt) {

        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.WARNING, "Erro ao fechar statement", ex);
        } finally {
            fecharConexao(con);
        }
    }

    public static void fecharConexao(
            Connection con, PreparedStatement stmt, ResultSet rs) {

        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.WARNING, "Erro ao fechar ResultSet", ex);
        } finally {
            fecharConexao(con, stmt);
        }
    }
}
