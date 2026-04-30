import java.awt.*;
import javax.swing.*;

public class Register extends BaseFrame {
    private JTextField txtNama;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JButton btnDaftar;
    private JLabel lbldaftar;
    
    public Register(){
        super("Daftar - Platform Donasi", 900, 700);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(0, 0));
        initUI();
    }
    
    @Override
    public void initUI() {
        JPanel panelHeader = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(70, 150, 220), getWidth(), 0, new Color(100, 180, 255));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelHeader.setPreferredSize(new Dimension(900, 120));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        JLabel lblHeaderTitle = new JLabel("Bergabung Sekarang");
        lblHeaderTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblHeaderTitle.setForeground(Color.WHITE);
        panelHeader.add(lblHeaderTitle, BorderLayout.CENTER);
        add(panelHeader, BorderLayout.NORTH);
        
        // PANEL UTAMA
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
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
        cardPanel.setPreferredSize(new Dimension(420, 520));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(35, 35, 35, 35));
        
        GridBagConstraints gbcCard = new GridBagConstraints();
        gbcCard.gridx = 0;
        gbcCard.weightx = 1.0;
        gbcCard.fill = GridBagConstraints.HORIZONTAL;
        
        // judul kartu
        JLabel lblCardTitle = new JLabel("Buat Akun Baru");
        lblCardTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblCardTitle.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 0;
        gbcCard.insets = new Insets(0, 0, 22, 0);
        cardPanel.add(lblCardTitle, gbcCard);
        
        // Label & Input Nama
        JLabel lblNama = new JLabel("Nama Lengkap");
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNama.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 1;
        gbcCard.insets = new Insets(0, 0, 6, 0);
        cardPanel.add(lblNama, gbcCard);
        
        txtNama = new JTextField();
        txtNama.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNama.setPreferredSize(new Dimension(350, 40));
        txtNama.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbcCard.gridy = 2;
        gbcCard.insets = new Insets(0, 0, 14, 0);
        cardPanel.add(txtNama, gbcCard);
        
        // Label & Input Email
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblEmail.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 3;
        gbcCard.insets = new Insets(0, 0, 6, 0);
        cardPanel.add(lblEmail, gbcCard);
        
        txtEmail = new JTextField();
        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtEmail.setPreferredSize(new Dimension(350, 40));
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbcCard.gridy = 4;
        gbcCard.insets = new Insets(0, 0, 14, 0);
        cardPanel.add(txtEmail, gbcCard);
        
        // Label & Input Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 5;
        gbcCard.insets = new Insets(0, 0, 6, 0);
        cardPanel.add(lblPassword, gbcCard);
        
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPassword.setPreferredSize(new Dimension(350, 40));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbcCard.gridy = 6;
        gbcCard.insets = new Insets(0, 0, 14, 0);
        cardPanel.add(txtPassword, gbcCard);
        
        // Label & Input Confirm Password
        JLabel lblConfPassword = new JLabel("Konfirmasi Password");
        lblConfPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblConfPassword.setForeground(new Color(50, 50, 50));
        gbcCard.gridy = 7;
        gbcCard.insets = new Insets(0, 0, 6, 0);
        cardPanel.add(lblConfPassword, gbcCard);
        
        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtConfirmPassword.setPreferredSize(new Dimension(350, 40));
        txtConfirmPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbcCard.gridy = 8;
        gbcCard.insets = new Insets(0, 0, 22, 0);
        cardPanel.add(txtConfirmPassword, gbcCard);
        
        // Tombol Daftar
        btnDaftar = new JButton("Daftar Sekarang") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color btnColor = new Color(76, 175, 80);
                if (getModel().isArmed()) {
                    btnColor = new Color(56, 155, 60);
                } else if (getModel().isRollover()) {
                    btnColor = new Color(100, 200, 120);
                }
                
                g2d.setColor(btnColor);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        btnDaftar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDaftar.setForeground(Color.WHITE);
        btnDaftar.setFocusPainted(false);
        btnDaftar.setContentAreaFilled(false);
        btnDaftar.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btnDaftar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDaftar.setPreferredSize(new Dimension(350, 45));
        gbcCard.gridy = 9;
        gbcCard.insets = new Insets(0, 0, 16, 0);
        cardPanel.add(btnDaftar, gbcCard);
        
        // Text Login
        JLabel lblTanya = new JLabel("Sudah punya akun?");
        lblTanya.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTanya.setForeground(new Color(120, 120, 120));
        lblTanya.setHorizontalAlignment(SwingConstants.CENTER);
        gbcCard.gridy = 10;
        gbcCard.insets = new Insets(0, 0, 4, 0);
        cardPanel.add(lblTanya, gbcCard);
        
        // Link Login
        lbldaftar = new JLabel("<html><u>Login</u></html>");
        lbldaftar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbldaftar.setForeground(new Color(70, 150, 220));
        lbldaftar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lbldaftar.setHorizontalAlignment(SwingConstants.CENTER);
        gbcCard.gridy = 11;
        gbcCard.insets = new Insets(0, 0, 0, 0);
        cardPanel.add(lbldaftar, gbcCard);
        
        btnDaftar.addActionListener(e -> AksiDaftar());
        
        lbldaftar.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new login().setVisible(true);
                dispose();
            }
        });
        
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.gridx = 0;
        gbcMain.gridy = 0;
        gbcMain.anchor = GridBagConstraints.CENTER;
        mainPanel.add(cardPanel, gbcMain);
    }
    
    private boolean isAlphanumeric(String password) {
        for (char c : password.toCharArray()) {
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9'))) {
                return false;
            }
        }
        return true;
    }
    private void AksiDaftar(){
        String username = txtNama.getText().trim();
        String password = new String(txtPassword.getPassword());
        String email = txtEmail.getText().trim();
        String confirmPassword = txtConfirmPassword != null ? new String(txtConfirmPassword.getPassword()) : "";
        
        if (username.isEmpty() || password.isEmpty() || email.isEmpty() ) {
            JOptionPane.showMessageDialog(null, "Nama, Email, dan Password tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!email.contains("@gmail.com")) {
            JOptionPane.showMessageDialog(null, "Email tidak sesuai!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(null, "Password dan Confirm Password tidak sama!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
         if (password.length() < 6) {
            JOptionPane.showMessageDialog(null, "Password minimal harus 6 karakter!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
         }
        if (!isAlphanumeric(password)) {
            JOptionPane.showMessageDialog(null, "Password hanya boleh terdiri dari huruf (a-z, A-Z) dan angka (0-9)!\nTidak boleh ada spasi, koma, atau tanda khusus.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
         try {
           java.sql.Connection conn = koneksi.configDB(); 
           String sql = "INSERT INTO users (email, password, nama) VALUES (?, ?,?)";
           java.sql.PreparedStatement ps = conn.prepareStatement(sql);
           ps.setString(1, txtEmail.getText());
           ps.setString(2, new String(txtPassword.getPassword()));
           ps.setString(3, txtNama.getText());
    
           ps.executeUpdate();
           JOptionPane.showMessageDialog(this, "Data Tersimpan!");
        } catch (java.sql.SQLException | NullPointerException ex) {
           JOptionPane.showMessageDialog(this, "Gagal Simpan: " + ex.getMessage());
        }
         new login().setVisible(true);
         this.dispose();
    }
}
    

