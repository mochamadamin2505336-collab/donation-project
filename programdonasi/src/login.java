import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class login extends JFrame {
    
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblDaftar;
    public static int idUserLogin;

    public login() {
        setTitle("Login - Platform Donasi");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(0, 0));
        
        // HEADER 
        JPanel panelHeader = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(70, 150, 220), getWidth(), 0, new Color(100, 180, 255));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                try {
                    ImageIcon icon = new ImageIcon(getClass().getResource("/4254b1acecb192c66a28412014709b66.jpg 2 (4).png"));
                    Image img = icon.getImage().getScaledInstance(350, 120, Image.SCALE_SMOOTH);
                    g2d.drawImage(img, getWidth() - 370, -10, this); 
                } catch (Exception e) {
                }
            }
        };
        panelHeader.setPreferredSize(new Dimension(900, 120));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        JLabel lblHeaderTitle = new JLabel("Halo Dermawan");
        lblHeaderTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblHeaderTitle.setForeground(Color.WHITE);
        panelHeader.add(lblHeaderTitle, BorderLayout.CENTER);
        add(panelHeader, BorderLayout.NORTH);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 40, 0));
        add(mainPanel, BorderLayout.CENTER);
        
        // panel kartu
        JPanel cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(0, 0, 0, 20));
                g2d.fillRoundRect(2, 2, getWidth()-4, getHeight()-4, 15, 15);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth()-2, getHeight()-2, 15, 15);
                super.paintComponent(g);
            }
        };
        cardPanel.setLayout(new GridBagLayout());
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setOpaque(false);
        cardPanel.setPreferredSize(new Dimension(420, 380));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(40, 35, 40, 35));
        
        GridBagConstraints gbcCard = new GridBagConstraints();
        gbcCard.gridx = 0;
        gbcCard.weightx = 1.0;
        gbcCard.fill = GridBagConstraints.HORIZONTAL;
        gbcCard.insets = new Insets(0, 0, 0, 0);
        
        // judul dalam card
        JLabel lblCardTitle = new JLabel("Login Akun");
        lblCardTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblCardTitle.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 0;
        gbcCard.insets = new Insets(0, 0, 25, 0);
        cardPanel.add(lblCardTitle, gbcCard);
        
        // Label Nama
        JLabel lblUsername = new JLabel("Nama");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsername.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 1;
        gbcCard.insets = new Insets(0, 0, 8, 0);
        cardPanel.add(lblUsername, gbcCard);
        
        // Input Nama
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtUsername.setPreferredSize(new Dimension(350, 42));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbcCard.gridy = 2;
        gbcCard.insets = new Insets(0, 0, 18, 0);
        cardPanel.add(txtUsername, gbcCard);
        
        // Label Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 3;
        gbcCard.insets = new Insets(0, 0, 8, 0);
        cardPanel.add(lblPassword, gbcCard);
        
        // Input Password
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPassword.setPreferredSize(new Dimension(350, 42));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbcCard.gridy = 4;
        gbcCard.insets = new Insets(0, 0, 28, 0);
        cardPanel.add(txtPassword, gbcCard);
        
        // Tombol Login
        btnLogin = new JButton("Login") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color btnColor = new Color(70, 150, 220);
                if (getModel().isArmed()) {
                    btnColor = new Color(50, 130, 200);
                } else if (getModel().isRollover()) {
                    btnColor = new Color(90, 170, 240);
                }
                
                g2d.setColor(btnColor);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setContentAreaFilled(false);
        btnLogin.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setPreferredSize(new Dimension(350, 45));
        gbcCard.gridy = 5;
        gbcCard.insets = new Insets(0, 0, 20, 0);
        cardPanel.add(btnLogin, gbcCard);
        
        // Text Daftar
        JLabel lblTanya = new JLabel("Belum punya akun?");
        lblTanya.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTanya.setForeground(new Color(120, 120, 120));
        lblTanya.setHorizontalAlignment(SwingConstants.CENTER);
        gbcCard.gridy = 6;
        gbcCard.insets = new Insets(0, 0, 5, 0);
        cardPanel.add(lblTanya, gbcCard);
        
        // Link Daftar
        lblDaftar = new JLabel("<html><u>daftar</u></html>");
        lblDaftar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblDaftar.setForeground(new Color(70, 150, 220));
        lblDaftar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblDaftar.setHorizontalAlignment(SwingConstants.CENTER);
        gbcCard.gridy = 7;
        gbcCard.insets = new Insets(0, 0, 0, 0);
        cardPanel.add(lblDaftar, gbcCard);
        
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.gridx = 0;
        gbcMain.gridy = 0;
        gbcMain.anchor = GridBagConstraints.CENTER;
        mainPanel.add(cardPanel, gbcMain);
        
        // Event Listeners
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aksiLogin();
            }
        });

        lblDaftar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
               new Register().setVisible(true); 
               dispose();
            }
        });
    }

    // LOGIKA LOGIN DATABASE 
    private void aksiLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Connection conn = koneksi.configDB();
            String sql = "SELECT * FROM users WHERE nama=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role"); 
                idUserLogin = rs.getInt("id_user");

                if (role.equalsIgnoreCase("admin")) {
                    JOptionPane.showMessageDialog(this, "Selamat Datang Admin!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    new admin().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Login Berhasil!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    new home(idUserLogin).setVisible(true);
                }
                this.dispose(); 
            } else {
                JOptionPane.showMessageDialog(this, "Username atau Password Salah!", "Gagal", JOptionPane.ERROR_MESSAGE);
                txtPassword.setText("");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error Koneksi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
