import java.awt.*;
import javax.swing.*;

public class pembayaran extends BaseFrame {
    private int idKegiatanTerpilih;
    private JTextField txtNominal;
    private JButton btnTransfer, btnQRIS, btnBatal;

    public pembayaran(int idKegiatan) {
        super("Metode Pembayaran", 500, 650);
        this.idKegiatanTerpilih = idKegiatan;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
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
                GradientPaint gradient = new GradientPaint(0, 0, new Color(70, 150, 220), 
                    getWidth(), 0, new Color(100, 180, 255));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelHeader.setPreferredSize(new Dimension(500, 70));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel lblTitle = new JLabel("Pilih Metode Pembayaran");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        panelHeader.add(lblTitle, BorderLayout.CENTER);
        add(panelHeader, BorderLayout.NORTH);
        
        // Panel Utama
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(new Color(245, 247, 250));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 15, 12, 15);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Label Nominal Donasi
        JLabel lblNominal = new JLabel("Masukkan Nominal Donasi (Rp):");
        lblNominal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNominal.setForeground(new Color(50, 50, 50));
        gbc.gridy = 0;
        contentPanel.add(lblNominal, gbc);

        // Field Input Nominal
        txtNominal = new JTextField();
        txtNominal.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNominal.setPreferredSize(new Dimension(400, 40));
        txtNominal.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbc.gridy = 1;
        contentPanel.add(txtNominal, gbc);
        
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(220, 225, 235));
        gbc.gridy = 2;
        gbc.insets = new Insets(15, 0, 15, 0);
        contentPanel.add(separator, gbc);
        gbc.insets = new Insets(12, 15, 12, 15);
        
        // Label Pilih Metode
        JLabel lblMetode = new JLabel("Pilih Metode Pembayaran:");
        lblMetode.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblMetode.setForeground(new Color(50, 50, 50));
        gbc.gridy = 3;
        contentPanel.add(lblMetode, gbc);
        
        // Button Transfer Bank
        btnTransfer = createModernButton("Transfer Bank", new Color(100, 180, 255));
        gbc.gridy = 4;
        contentPanel.add(btnTransfer, gbc);

        // Button QRIS
        btnQRIS = createModernButton("QRIS (Bayar Instan)", new Color(76, 175, 80));
        gbc.gridy = 5;
        contentPanel.add(btnQRIS, gbc);

        // Button Batal
        btnBatal = createModernButton("Batal Donasi", new Color(220, 100, 100));
        gbc.gridy = 6;
        contentPanel.add(btnBatal, gbc);
        
        add(contentPanel, BorderLayout.CENTER);
        
        btnTransfer.addActionListener(e -> {
            if (txtNominal.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Silahkan isi nominal donasi terlebih dahulu!", 
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String[] banks = {"BCA", "Mandiri", "BNI", "BRI"};
            String bank = (String) JOptionPane.showInputDialog(this, "Pilih Bank:", "Transfer Bank",
                    JOptionPane.QUESTION_MESSAGE, null, banks, banks[0]);
        
            if (bank != null) {
                try {
                    double jumlah = Double.parseDouble(txtNominal.getText());
                    simpanDonasi("Transfer - " + bank, jumlah);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Masukkan angka yang valid!", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnQRIS.addActionListener(e -> {
            if (txtNominal.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Silahkan isi nominal donasi terlebih dahulu!", 
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                double jumlah = Double.parseDouble(txtNominal.getText());
                
                if (tampilkanQRIS()) {
                    simpanDonasi("QRIS", jumlah);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Masukkan angka yang valid!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnBatal.addActionListener(e -> this.dispose());
    }
    
    private JButton createModernButton(String text, Color bgColor) {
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
        
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(400, 45));
        
        return btn;
    }

    private boolean tampilkanQRIS() {
        final boolean[] bayarDikonfirm = {false};
        
        JDialog dialogQRIS = new JDialog(this, "Pembayaran QRIS", true);
        dialogQRIS.setSize(500, 550);
        dialogQRIS.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialogQRIS.setLocationRelativeTo(this);
        dialogQRIS.getContentPane().setBackground(new Color(245, 247, 250));
        dialogQRIS.setLayout(new BorderLayout(0, 0));
        
        // Header QRIS
        JPanel panelHeaderQRIS = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(70, 150, 220), 
                    getWidth(), 0, new Color(100, 180, 255));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelHeaderQRIS.setPreferredSize(new Dimension(500, 70));
        panelHeaderQRIS.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel lblHeaderQRIS = new JLabel("Pembayaran QRIS");
        lblHeaderQRIS.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblHeaderQRIS.setForeground(Color.WHITE);
        panelHeaderQRIS.add(lblHeaderQRIS, BorderLayout.CENTER);
        dialogQRIS.add(panelHeaderQRIS, BorderLayout.NORTH);
        
        // QRIS
        JPanel panelContent = new JPanel(new GridBagLayout());
        panelContent.setBackground(new Color(245, 247, 250));
        panelContent.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        
        JLabel lblInstruksi = new JLabel("Scan QR Code dengan aplikasi e-wallet atau mobile banking");
        lblInstruksi.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInstruksi.setForeground(new Color(100, 100, 100));
        lblInstruksi.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        panelContent.add(lblInstruksi, gbc);
        
        // QR Panel
        JPanel panelQRCode = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(0, 0, 0, 15));
                g2d.fillRoundRect(2, 2, getWidth()-4, getHeight()-4, 8, 8);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth()-2, getHeight()-2, 8, 8);
                super.paintComponent(g);
            }
        };
        panelQRCode.setBackground(Color.WHITE);
        panelQRCode.setOpaque(false);
        panelQRCode.setPreferredSize(new Dimension(280, 280));
        panelQRCode.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblQRIS = new JLabel();
        try {
            ImageIcon qrisIcon = new ImageIcon(getClass().getResource("/icon/qris.jpeg"));
            Image qrisImage = qrisIcon.getImage().getScaledInstance(240, 240, Image.SCALE_SMOOTH);
            lblQRIS.setIcon(new ImageIcon(qrisImage));
        } catch (Exception e) {
            lblQRIS.setText("[QRIS Code]");
            lblQRIS.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            lblQRIS.setHorizontalAlignment(SwingConstants.CENTER);
            lblQRIS.setForeground(new Color(150, 150, 150));
            lblQRIS.setPreferredSize(new Dimension(240, 240));
        }
        panelQRCode.add(lblQRIS);
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 0, 10, 0);
        panelContent.add(panelQRCode, gbc);
        
        // Info
        JLabel lblInfo = new JLabel("Pastikan saldo e-wallet atau rekening Anda mencukupi");
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblInfo.setForeground(new Color(120, 130, 150));
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 10, 0);
        panelContent.add(lblInfo, gbc);
        
        dialogQRIS.add(panelContent, BorderLayout.CENTER);
        
        // Footer QRIS
        JPanel panelFooter = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
        panelFooter.setBackground(new Color(245, 247, 250));
        
        JButton btnKonfirm = new JButton("Pembayaran Selesai") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(76, 175, 80));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        btnKonfirm.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnKonfirm.setForeground(Color.WHITE);
        btnKonfirm.setFocusPainted(false);
        btnKonfirm.setContentAreaFilled(false);
        btnKonfirm.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnKonfirm.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JButton btnBatalQRIS = new JButton("Batal") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(220, 100, 100));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        btnBatalQRIS.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBatalQRIS.setForeground(Color.WHITE);
        btnBatalQRIS.setFocusPainted(false);
        btnBatalQRIS.setContentAreaFilled(false);
        btnBatalQRIS.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnBatalQRIS.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnKonfirm.addActionListener(e -> {
            bayarDikonfirm[0] = true;
            dialogQRIS.dispose();
        });
        
        btnBatalQRIS.addActionListener(e -> {
            bayarDikonfirm[0] = false;
            dialogQRIS.dispose();
        });
        
        panelFooter.add(btnKonfirm);
        panelFooter.add(btnBatalQRIS);
        dialogQRIS.add(panelFooter, BorderLayout.SOUTH);
        
        dialogQRIS.setVisible(true);
        
        return bayarDikonfirm[0];
    }

    private void simpanDonasi(String metode, double jumlah) {
        try {
            java.sql.Connection conn = koneksi.configDB();
            String sql = "INSERT INTO donasi (id_user, id_kegiatan, jumlah_donasi, tanggal_donasi, metode_pembayaran) VALUES (?, ?, ?, ?, ?)";
            
            java.sql.PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, login.idUserLogin); 
            ps.setInt(2, idKegiatanTerpilih); 
            ps.setDouble(3, jumlah);
            ps.setString(4, java.time.LocalDate.now().toString());
            ps.setString(5, metode);

            ps.executeUpdate();
            
            // Success Dialog 
            JDialog successDialog = new JDialog(this, "Donasi Berhasil", true);
            successDialog.setSize(480, 380);
            successDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            successDialog.setLocationRelativeTo(this);
            successDialog.setLayout(new BorderLayout(0, 0));
            successDialog.getContentPane().setBackground(new Color(245, 247, 250));
            
            // Header Success 
            JPanel headerSuccess = new JPanel(new BorderLayout()) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    GradientPaint gradient = new GradientPaint(0, 0, new Color(76, 175, 80), 
                        getWidth(), 0, new Color(100, 200, 120));
                    g2d.setPaint(gradient);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            };
            headerSuccess.setPreferredSize(new Dimension(480, 90));
            headerSuccess.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
            
            JLabel lblSuccess = new JLabel("Donasi Berhasil!");
            lblSuccess.setFont(new Font("Segoe UI", Font.BOLD, 28));
            lblSuccess.setForeground(Color.WHITE);
            lblSuccess.setHorizontalAlignment(SwingConstants.CENTER);
            headerSuccess.add(lblSuccess, BorderLayout.CENTER);
            successDialog.add(headerSuccess, BorderLayout.NORTH);
            
            // Content Success 
            JPanel contentSuccess = new JPanel(new GridBagLayout());
            contentSuccess.setBackground(new Color(245, 247, 250));
            contentSuccess.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
            GridBagConstraints gbcSuccess = new GridBagConstraints();
            gbcSuccess.gridx = 0;
            gbcSuccess.weightx = 1.0;
            gbcSuccess.insets = new Insets(12, 0, 12, 0);
            
            // Amount Card 
            JPanel amountCard = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(new Color(0, 0, 0, 20));
                    g2d.fillRoundRect(2, 2, getWidth()-4, getHeight()-4, 12, 12);
                    g2d.setColor(Color.WHITE);
                    g2d.fillRoundRect(0, 0, getWidth()-2, getHeight()-2, 12, 12);
                    g2d.setColor(new Color(220, 225, 235));
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawRoundRect(0, 0, getWidth()-2, getHeight()-2, 12, 12);
                }
            };
            amountCard.setLayout(new GridBagLayout());
            amountCard.setBackground(Color.WHITE);
            amountCard.setOpaque(false);
            amountCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            amountCard.setPreferredSize(new Dimension(420, 100));
            
            GridBagConstraints gbcAmount = new GridBagConstraints();
            gbcAmount.gridx = 0;
            gbcAmount.weightx = 1.0;
            
            JLabel lblAmountLabel = new JLabel("Jumlah Donasi:");
            lblAmountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            lblAmountLabel.setForeground(new Color(120, 130, 150));
            gbcAmount.gridy = 0;
            gbcAmount.insets = new Insets(0, 0, 8, 0);
            amountCard.add(lblAmountLabel, gbcAmount);
            
            JLabel lblAmountValue = new JLabel("Rp " + String.format("%,.0f", jumlah));
            lblAmountValue.setFont(new Font("Segoe UI", Font.BOLD, 24));
            lblAmountValue.setForeground(new Color(76, 175, 80));
            lblAmountValue.setHorizontalAlignment(SwingConstants.CENTER);
            gbcAmount.gridy = 1;
            gbcAmount.insets = new Insets(0, 0, 8, 0);
            amountCard.add(lblAmountValue, gbcAmount);
            
            JLabel lblMethodLabel = new JLabel("Metode: " + metode);
            lblMethodLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            lblMethodLabel.setForeground(new Color(150, 150, 150));
            gbcAmount.gridy = 2;
            gbcAmount.insets = new Insets(0, 0, 0, 0);
            amountCard.add(lblMethodLabel, gbcAmount);
            
            gbcSuccess.gridy = 1;
            gbcSuccess.insets = new Insets(5, 0, 20, 0);
            contentSuccess.add(amountCard, gbcSuccess);
            
            // Info 
            JLabel lblInfo = new JLabel("Riwayat donasi Anda dapat dilihat di menu riwayat");
            lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 11));
            lblInfo.setForeground(new Color(120, 130, 150));
            lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
            gbcSuccess.gridy = 2;
            gbcSuccess.insets = new Insets(10, 0, 0, 0);
            contentSuccess.add(lblInfo, gbcSuccess);
            
            successDialog.add(contentSuccess, BorderLayout.CENTER);
            
            // Footer Success 
            JPanel footerSuccess = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
            footerSuccess.setBackground(new Color(245, 247, 250));
            footerSuccess.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));
            
            JButton btnClose = new JButton("Kembali ke Beranda") {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    Color color = new Color(76, 175, 80);
                    if (getModel().isArmed()) {
                        color = new Color(56, 155, 60);
                    } else if (getModel().isRollover()) {
                        color = new Color(100, 200, 120);
                    }
                    
                    g2d.setColor(color);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    super.paintComponent(g);
                }
            };
            btnClose.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btnClose.setForeground(Color.WHITE);
            btnClose.setFocusPainted(false);
            btnClose.setContentAreaFilled(false);
            btnClose.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
            btnClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnClose.setPreferredSize(new Dimension(300, 45));
            btnClose.addActionListener(e -> {
                successDialog.dispose();
                pembayaran.this.dispose();
            });
            
            footerSuccess.add(btnClose);
            successDialog.add(footerSuccess, BorderLayout.SOUTH);
            successDialog.setVisible(true);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
