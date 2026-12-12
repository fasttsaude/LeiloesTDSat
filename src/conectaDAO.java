
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {

        Connection conn = null;

        try {
            String url = "jdbc:mysql://localhost:3306/uc11";
            String usuario = "root";
            String senha = "1303";

            conn = DriverManager.getConnection(url, usuario, senha);

        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao conectar ao banco de dados: " + erro.getMessage());
        }

        return conn;
    }
}
