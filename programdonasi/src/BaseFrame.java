import java.awt.*;
import javax.swing.*;

public abstract class BaseFrame extends JFrame {
    
    // Constructor abstrak untuk setup dasar
    public BaseFrame(String title, int width, int height) {
        setTitle(title);
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    // Abstract method - harus diimplementasikan oleh subclass
    public abstract void initUI();
    
    // ========== OVERLOADED METHOD: createButton ==========
    protected JButton createButton(String text) {
        return createButton(text, new Color(70, 150, 220), 350, 45);
    }
    
    protected JButton createButton(String text, Color bgColor) {
        return createButton(text, bgColor, 350, 45);
    }
    
    protected JButton createButton(String text, Color bgColor, int width, int height) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color color = bgColor;
                if (getModel().isArmed()) {
                    color = new Color(
                        Math.max(bgColor.getRed() - 20, 0),
                        Math.max(bgColor.getGreen() - 20, 0),
                        Math.max(bgColor.getBlue() - 20, 0)
                    );
                } else if (getModel().isRollover()) {
                    color = new Color(
                        Math.min(bgColor.getRed() + 20, 255),
                        Math.min(bgColor.getGreen() + 20, 255),
                        Math.min(bgColor.getBlue() + 20, 255)
                    );
                }
                g2d.setColor(color);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(width, height));
        
        return btn;
    }
    
    // ========== OVERLOADED METHOD: createLabel ==========
    protected JLabel createLabel(String text) {
        return createLabel(text, new Font("Segoe UI", Font.PLAIN, 12), new Color(50, 50, 50));
    }
    
    protected JLabel createLabel(String text, Font font) {
        return createLabel(text, font, new Color(50, 50, 50));
    }
    
    protected JLabel createLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(color);
        return lbl;
    }
    
    // ========== OVERLOADED METHOD: createTextField ==========
    protected JTextField createTextField() {
        return createTextField(350, 40);
    }
    
    protected JTextField createTextField(int width, int height) {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setPreferredSize(new Dimension(width, height));
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return txt;
    }
    
    // ========== OVERLOADED METHOD: createPanel ==========
    protected JPanel createPanel() {
        return createPanel(new Color(245, 247, 250));
    }
    
    protected JPanel createPanel(Color bgColor) {
        JPanel pnl = new JPanel();
        pnl.setBackground(bgColor);
        return pnl;
    }
    
    protected JPanel createPanel(Color bgColor, LayoutManager layout) {
        JPanel pnl = new JPanel(layout);
        pnl.setBackground(bgColor);
        return pnl;
    }
}
