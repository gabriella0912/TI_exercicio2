package exercicio2;
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection conectar() {

        Connection conn = null;

        try {

            String url = "jdbc:postgresql://localhost:5432/exercicio2";
            String usuario = "postgres";
            String senha = "0912";
            conn = DriverManager.getConnection(url, usuario, senha);

            System.out.println("Conectado ao banco!");

        } catch (Exception e) {

            System.out.println("Erro na conexão com o banco");
            e.printStackTrace();

        }

        return conn;
    }
}
