package Database;

import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        Connection conexao = ConexaoBD.conectar();

        if (conexao != null) {
            System.out.println("Banco conectado com sucesso!");
        } else {
            System.out.println("Falha na conexao!");
        }
    }
}


