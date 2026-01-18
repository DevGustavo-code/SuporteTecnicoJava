package dao;

import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {
        try (Connection con = Conexao.getConnection()) {
            System.out.println("Conexão com MySQL realizada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro na conexão:");
            e.printStackTrace();
        }
    }
}
