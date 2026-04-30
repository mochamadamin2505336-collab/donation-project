import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DecimalFormat;
import javax.swing.*;

public class home extends BaseFrame {
    private JPanel gridPanel;
    private int idUser;
    
    public home(int idUser) {
        super("Platform Donasi - Daftar Kegiatan Sosial", 1200, 750);
        this.idUser = idUser;
        getContentPane().setBackground(new Color(245, 247, 250)); // Background lebih modern
        setLayout(new BorderLayout(0, 0));
        initUI();
        
        JPanel panelHeaderTop = new JPanel(new BorderLayout(0, 0)) {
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
        panelHeaderTop.setPreferredSize(new Dimension(1200, 100));
        panelHeaderTop.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        // Panel Icon
        JPanel panelIconsKiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        panelIconsKiri.setOpaque(false);
        
        // Label Riwayat Donasi dengan design modern
        JLabel lblRiwayat = createModernIconButton(
            "/icon/riwayat 1.png",
            "Riwayat Donasi",
            new Color(255, 255, 255),
            () -> lihatRiwayatDonasi()
        );
        
        // Label Ganti Akun dengan design modern
        JLabel lblGantiAkun = createModernIconButton(
            "/icon/ganti akun 1.png",
            "Ganti Akun",
            new Color(255, 255, 255),
            () -> gantiAkun()
        );
        
        panelIconsKiri.add(lblRiwayat);
        panelIconsKiri.add(lblGantiAkun);
        panelHeaderTop.add(panelIconsKiri, BorderLayout.WEST);
        
        // Header 
        JLabel header = new JLabel("Bergabunglah dengan Kami, Dermawan!");
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setForeground(Color.WHITE);
        header.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeaderTop.add(header, BorderLayout.CENTER);
        
        add(panelHeaderTop, BorderLayout.NORTH);
        
        // Panel utama 
        JPanel mainContentPanel = new JPanel(new BorderLayout());
        mainContentPanel.setBackground(new Color(245, 247, 250));
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        // Header kegiatan
        JLabel titleKegiatan = new JLabel("Kegiatan Donasi Tersedia");
        titleKegiatan.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleKegiatan.setForeground(new Color(50, 50, 50));
        titleKegiatan.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainContentPanel.add(titleKegiatan, BorderLayout.NORTH);
        
        gridPanel = new JPanel(new GridLayout(0, 3, 25, 25)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setBackground(new Color(245, 247, 250));
            }
        };
        gridPanel.setBackground(new Color(245, 247, 250));
        
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(null);
        scrollPane.setBackground(new Color(245, 247, 250));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setBackground(new Color(245, 247, 250));
        mainContentPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(mainContentPanel, BorderLayout.CENTER);
    }
    
    @Override
    public void initUI() {
        tampilkanKegiatanDariDatabase();
    }

    private void tampilkanKegiatanDariDatabase() {
        try {
            javax.swing.SwingUtilities.invokeLater(() -> {
                gridPanel.removeAll();
            });
            
            Connection conn = koneksi.configDB();
            Statement st = conn.createStatement();
            String sql = "SELECT k.*, " +
             "(SELECT SUM(jumlah_donasi) FROM donasi WHERE id_kegiatan = k.id_kegiatan) as terkumpul " +
             "FROM kegiatan k " +
             "HAVING terkumpul IS NULL OR terkumpul < k.target_donasi " +
             "ORDER BY k.id_kegiatan DESC";
            ResultSet rs = st.executeQuery(sql);

            java.util.List<JPanel> kartuList = new java.util.ArrayList<>();
            while (rs.next()) {
                String nama = rs.getString("nama_kegiatan");
                String desc = rs.getString("deskripsi");
                String target = rs.getString("target_donasi");
                String id = rs.getString("id_kegiatan");
                
                kartuList.add(buatKartuDonasi(id, nama, desc, target));
            }
            
            javax.swing.SwingUtilities.invokeLater(() -> {
                for (JPanel kartu : kartuList) {
                    gridPanel.add(kartu);
                }
                gridPanel.revalidate();
                gridPanel.repaint();
            });

        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    private JLabel createModernIconButton(String iconPath, String tooltip, Color bgColor, Runnable action) {
        JLabel label = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(bgColor);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
            Image img = icon.getImage().getScaledInstance(28, 28, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            System.out.println("Gagal load icon: " + e.getMessage());
        }
        
        label.setPreferredSize(new Dimension(50, 50));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        label.setToolTipText(tooltip);
        label.setOpaque(false);
        
        label.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                action.run();
            }
        });
        
        return label;
    }
    
    private JPanel Kartu(String id, String judul, String desc, String target) {
        JPanel kartu = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(0, 0, 0, 20));
                g2d.fillRoundRect(2, 2, getWidth()-4, getHeight()-4, 15, 15);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth()-2, getHeight()-2, 15, 15);
                g2d.setColor(new Color(220, 225, 235));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawRoundRect(0, 0, getWidth()-2, getHeight()-2, 15, 15);
            }
        };
        
        kartu.setLayout(new BorderLayout(12, 12));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        kartu.setOpaque(false);
        
        // Area Teks
        JPanel panelTeks = new JPanel(new GridLayout(3, 1, 5, 8));
        panelTeks.setBackground(Color.WHITE);
        panelTeks.setOpaque(false);

        JLabel lblJudul = new JLabel("<html><body style='width: 150px'><b>" + judul + "</b></body></html>");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setForeground(new Color(30, 40, 60));
        
        JLabel lblDesc = new JLabel("<html><body style='width: 150px'><font size='2'>" + desc + "</font></body></html>");
        lblDesc.setForeground(new Color(120, 130, 150));
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        double angkaTarget = Double.parseDouble(target);
        DecimalFormat formatRupiah = new DecimalFormat("###,###,###");

        JLabel lblTarget = new JLabel("Target: Rp " + formatRupiah.format(angkaTarget));
        lblTarget.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTarget.setForeground(new Color(76, 175, 80));

        panelTeks.add(lblJudul);
        panelTeks.add(lblDesc);
        panelTeks.add(lblTarget);
        
        JButton btnDonasi = new JButton("Donasi Sekarang") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isArmed()) {
                    g2d.setColor(new Color(56, 155, 60));
                } else if (getModel().isRollover()) {
                    g2d.setColor(new Color(76, 175, 80));
                } else {
                    g2d.setColor(new Color(76, 175, 80));
                }
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        
        btnDonasi.setForeground(Color.WHITE);
        btnDonasi.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnDonasi.setFocusPainted(false);
        btnDonasi.setContentAreaFilled(false);
        btnDonasi.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        btnDonasi.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDonasi.addActionListener(e -> {
            new pembayaran(Integer.parseInt(id)).setVisible(true);
        });

        kartu.add(panelTeks, BorderLayout.CENTER);
        kartu.add(btnDonasi, BorderLayout.SOUTH);

        return kartu;
    }
    
    private JPanel buatKartuDonasi(String id, String judul, String desc, String target) {
        return Kartu(id, judul, desc, target);
    }
    
    private void lihatRiwayatDonasi() {
        JDialog dialogRiwayat = new JDialog(this, "Riwayat Donasi Saya", true);
        dialogRiwayat.setSize(800, 500);
        dialogRiwayat.setLocationRelativeTo(this);
        dialogRiwayat.setLayout(new BorderLayout(0, 0));
        dialogRiwayat.getContentPane().setBackground(new Color(245, 247, 250));
        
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
        panelHeader.setPreferredSize(new Dimension(800, 70));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        
        JLabel lblTitel = new JLabel("Riwayat Donasi Anda");
        lblTitel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitel.setForeground(Color.WHITE);
        panelHeader.add(lblTitel, BorderLayout.CENTER);
        dialogRiwayat.add(panelHeader, BorderLayout.NORTH);
        
        // Panel Utama
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 247, 250));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] kolom = {"Kegiatan", "Jumlah Donasi", "Tanggal"};
        javax.swing.table.DefaultTableModel modelRiwayat = new javax.swing.table.DefaultTableModel(kolom, 0);
        JTable tabelRiwayat = new JTable(modelRiwayat);
        tabelRiwayat.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabelRiwayat.setRowHeight(32);
        tabelRiwayat.setBackground(Color.WHITE);
        tabelRiwayat.setGridColor(new Color(220, 225, 235));
        tabelRiwayat.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabelRiwayat.getTableHeader().setBackground(new Color(100, 180, 255));
        tabelRiwayat.getTableHeader().setForeground(Color.GRAY);
        tabelRiwayat.getTableHeader().setPreferredSize(new Dimension(0, 35));
        
        try {
            Connection conn = koneksi.configDB();
            String sql = "SELECT k.nama_kegiatan, d.jumlah_donasi, d.tanggal_donasi " +
                         "FROM donasi d " +
                         "JOIN kegiatan k ON d.id_kegiatan = k.id_kegiatan " +
                         "WHERE d.id_user = ? " +
                         "ORDER BY d.tanggal_donasi DESC";
            
            java.sql.PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idUser);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                modelRiwayat.addRow(new Object[]{
                    rs.getString("nama_kegiatan"),
                    "Rp " + String.format("%,.0f", rs.getDouble("jumlah_donasi")),
                    rs.getString("tanggal_donasi")
                });
            }
            
            if (modelRiwayat.getRowCount() == 0) {
                JOptionPane.showMessageDialog(dialogRiwayat, "Anda belum memiliki riwayat donasi.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(dialogRiwayat, "Gagal memuat riwayat donasi: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        JScrollPane scrollPane = new JScrollPane(tabelRiwayat);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        dialogRiwayat.add(contentPanel, BorderLayout.CENTER);
        
        // Button 
        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panelBawah.setBackground(new Color(245, 247, 250));
        
        JButton btnTutup = new JButton("Tutup") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(100, 180, 255));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        btnTutup.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnTutup.setForeground(Color.WHITE);
        btnTutup.setFocusPainted(false);
        btnTutup.setContentAreaFilled(false);
        btnTutup.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btnTutup.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTutup.addActionListener(e -> dialogRiwayat.dispose());
        
        panelBawah.add(btnTutup);
        dialogRiwayat.add(panelBawah, BorderLayout.SOUTH);
        
        dialogRiwayat.setVisible(true);
    }
    
    private void gantiAkun() {
        int confirm = JOptionPane.showConfirmDialog(this, "Anda akan logout dan kembali ke halaman login. Lanjutkan?", "Konfirmasi Ganti Akun", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new login().setVisible(true);
        }
    }
}


  