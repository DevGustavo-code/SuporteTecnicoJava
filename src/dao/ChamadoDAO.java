package dao;

import model.Chamado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ChamadoDAO {

    public void abrirChamado(Chamado chamado) {
        String sql = """
            INSERT INTO chamados 
            (titulo, descricao, status, id_usuario, data_abertura)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, chamado.getTitulo());
            stmt.setString(2, chamado.getDescricao());
            stmt.setString(3, chamado.getStatus());
            stmt.setInt(4, chamado.getIdUsuario());
            stmt.setTimestamp(5, java.sql.Timestamp.valueOf(chamado.getDataAbertura()));

            stmt.executeUpdate();
            System.out.println("✔ Chamado aberto com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao abrir chamado");
            e.printStackTrace();
        }
    }

    public List<Chamado> listarChamados() {
        List<Chamado> chamados = new ArrayList<>();
        String sql = "SELECT * FROM chamados ORDER BY data_abertura DESC";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Chamado c = new Chamado();
                c.setId(rs.getInt("id"));
                c.setTitulo(rs.getString("titulo"));
                c.setDescricao(rs.getString("descricao"));
                c.setStatus(rs.getString("status"));
                c.setIdUsuario(rs.getInt("id_usuario"));
                c.setDataAbertura(rs.getTimestamp("data_abertura").toLocalDateTime());
                chamados.add(c);
            }

        } catch (Exception e) {
            System.out.println("Erro ao listar chamados");
            e.printStackTrace();
        }

        return chamados;
    }

    public void atualizarStatus(int idChamado, String status) {
        String sql = "UPDATE chamados SET status = ? WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, idChamado);
            stmt.executeUpdate();

            System.out.println("✔ Status atualizado!");

        } catch (Exception e) {
            System.out.println("Erro ao atualizar status");
            e.printStackTrace();
        }
    }

    public void registrarSolucao(int idChamado, String solucao) {
        String sql = """
            UPDATE chamados 
            SET descricao = CONCAT(descricao, '\n\nSolução: ', ?),
                status = 'FECHADO'
            WHERE id = ?
        """;

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, solucao);
            stmt.setInt(2, idChamado);
            stmt.executeUpdate();

            System.out.println("✔ Chamado fechado com solução registrada!");

        } catch (Exception e) {
            System.out.println("Erro ao registrar solução");
            e.printStackTrace();
        }
    }
}
