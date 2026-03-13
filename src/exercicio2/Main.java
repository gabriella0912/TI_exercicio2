package exercicio2;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Main {

    public static void main(String[] args) {

        Connection conn = Conexao.conectar();

        try {

            String sql = "INSERT INTO pessoa (nome, idade) VALUES (?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, "Gabriella");
            stmt.setInt(2, 20);

            stmt.execute();

            System.out.println("Pessoa inserida no banco!");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}