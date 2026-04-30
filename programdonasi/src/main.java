import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.sql.PreparedStatement;

public class main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Gagal mengatur Look and Feel: " + e.getMessage());
        }
        SwingUtilities.invokeLater(() -> {
            new login().setVisible(true);
        });
    }
}