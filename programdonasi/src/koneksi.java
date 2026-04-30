import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {
    private static Connection mysqlconfig;

    public static Connection configDB() {
        try {
            
            String url = "jdbc:mysql://localhost:3306/db_donasi"; 
            String user = "root";
            String pass = "";
            
            mysqlconfig = DriverManager.getConnection(url, user, pass);
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Koneksi ke Database Gagal: " + e.getMessage());
        }
        
        return mysqlconfig;
    }
}