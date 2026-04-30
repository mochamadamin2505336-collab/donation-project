import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class admin extends BaseFrame {
    public JTextField txtNama, txtTarget, txtTglMulai, txtTglSelesai;
    public JTextArea txtDeskripsi;
    public JTable tabelDonatur;
    public DefaultTableModel modelTabel;
    
    public admin() {
        super("Panel Admin - Kelola Donasi", 1300, 800);
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(15, 15));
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
        panelHeader.setPreferredSize(new Dimension(1300, 100));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel header = new JLabel("Dashboard Manajemen Donasi");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(Color.WHITE);
        panelHeader.add(header, BorderLayout.CENTER);
        add(panelHeader, BorderLayout.NORTH);

        // PANEL KIRI
        JPanel panelForm = new JPanel(new BorderLayout(10, 10));
        panelForm.setBackground(new Color(245, 247, 250));
        panelForm.setPreferredSize(new Dimension(400, 0));
        panelForm.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JPanel panelFields = new JPanel(new GridBagLayout());
        panelFields.setBackground(new Color(245, 247, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 0, 4, 0);
        gbc.weightx = 1.0;
        txtNama = new JTextField();
        txtNama.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtNama.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 1),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        txtNama.setPreferredSize(new Dimension(0, 28));
        txtDeskripsi = new JTextArea(12, 20);
        txtDeskripsi.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        txtDeskripsi.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 1),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        
        txtTarget = new JTextField();
        txtTarget.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtTarget.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 1),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        txtTarget.setPreferredSize(new Dimension(0, 28));
        
        txtTglMulai = new JTextField();
        txtTglMulai.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtTglMulai.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 1),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        txtTglMulai.setPreferredSize(new Dimension(0, 28));
        
        txtTglSelesai = new JTextField();
        txtTglSelesai.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtTglSelesai.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 255), 1),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        txtTglSelesai.setPreferredSize(new Dimension(0, 28)); 

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weighty = 0;
        JLabel lblNama = new JLabel("Nama Kegiatan:");
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblNama.setForeground(new Color(50, 50, 50));
        panelFields.add(lblNama, gbc);
        
        gbc.gridy = 1;
        panelFields.add(txtNama, gbc);
        
        gbc.gridy = 2;
        JLabel lblDesc = new JLabel("Deskripsi:");
        lblDesc.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblDesc.setForeground(new Color(50, 50, 50));
        panelFields.add(lblDesc, gbc);
        
        gbc.gridy = 3;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panelFields.add(new JScrollPane(txtDeskripsi), gbc);
        
        gbc.gridy = 4;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel lblTarget = new JLabel("Target Donasi (Angka):");
        lblTarget.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTarget.setForeground(new Color(50, 50, 50));
        panelFields.add(lblTarget, gbc);
        
        gbc.gridy = 5;
        panelFields.add(txtTarget, gbc);
        
        gbc.gridy = 6;
        JLabel lblMulai = new JLabel("Tanggal Mulai (YYYY-MM-DD):");
        lblMulai.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblMulai.setForeground(new Color(50, 50, 50));
        panelFields.add(lblMulai, gbc);
        
        gbc.gridy = 7;
        panelFields.add(txtTglMulai, gbc);
        
        gbc.gridy = 8;
        JLabel lblSelesai = new JLabel("Tanggal Selesai (YYYY-MM-DD):");
        lblSelesai.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblSelesai.setForeground(new Color(50, 50, 50));
        panelFields.add(lblSelesai, gbc);
        
        gbc.gridy = 9;
        panelFields.add(txtTglSelesai, gbc);

        panelForm.add(panelFields, BorderLayout.CENTER);

        JButton btnSimpan = AdminButton("Simpan", new Color(76, 175, 80));
        btnSimpan.addActionListener(e -> simpanKegiatan());
        
        JButton btnUpdate = AdminButton("Update Kegiatan", new Color(255, 180, 100));
        btnUpdate.addActionListener(e -> updateKegiatan());

        JButton btnHapus = AdminButton("Hapus Kegiatan", new Color(220, 100, 100));
        btnHapus.addActionListener(e -> hapusKegiatan());
        
        JButton btnLaporan = AdminButton("Lihat Detail", new Color(100, 180, 255));
        btnLaporan.addActionListener(e -> tampilkanLaporan());
        
        JPanel panelButtons = new JPanel(new GridLayout(4, 1, 8, 8));
        panelButtons.setBackground(new Color(245, 247, 250));
        panelButtons.add(btnSimpan);
        panelButtons.add(btnUpdate);
        panelButtons.add(btnHapus);
        panelButtons.add(btnLaporan);
        
        panelForm.add(panelButtons, BorderLayout.SOUTH);

        // PANEL KANAN 
        JPanel panelTabel = new JPanel(new BorderLayout(0, 10));
        panelTabel.setBackground(new Color(245, 247, 250));
        panelTabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel lblTabelTitle = new JLabel("Daftar Kegiatan Donasi");
        lblTabelTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTabelTitle.setForeground(new Color(50, 50, 50));
        panelTabel.add(lblTabelTitle, BorderLayout.NORTH);
        
        String[] kolom = {"ID", "Nama", "Target", "Mulai", "Selesai"};
        modelTabel = new DefaultTableModel(kolom, 0);
        tabelDonatur = new JTable(modelTabel);
        tabelDonatur.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        tabelDonatur.setRowHeight(28);
        tabelDonatur.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabelDonatur.getTableHeader().setBackground(new Color(100, 180, 255));
        tabelDonatur.getTableHeader().setForeground(Color.GRAY);
        
        JScrollPane scrollTabel = new JScrollPane(tabelDonatur);
        scrollTabel.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235), 1));
        panelTabel.add(scrollTabel, BorderLayout.CENTER);
        tabelDonatur.getColumnModel().getColumn(2).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                try {
                    double angka = Double.parseDouble(value.toString());
                    setText(String.format("%,.0f", angka));
                } catch (NumberFormatException e) {
                    setText(value.toString());
                }
                return c;
            }
        });
        
        JPanel container = new JPanel(new BorderLayout(15, 0));
        container.setBackground(new Color(245, 247, 250));
        container.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        container.add(panelForm, BorderLayout.WEST);
        container.add(panelTabel, BorderLayout.CENTER);
        add(container, BorderLayout.CENTER); 
        
        muatDataTabel();
    }
    
    private JButton AdminButton(String text, Color bgColor) {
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
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(360, 40));
        
        return btn;
    }
    // LOGIKA DATABASE 
    public void simpanKegiatan() {
        try {
            Connection conn = koneksi.configDB();
            String sql = "INSERT INTO kegiatan (nama_kegiatan, deskripsi, target_donasi, tanggal_mulai, tanggal_selesai) VALUES (?, ?, ?, ?, ?)";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNama.getText());
            ps.setString(2, txtDeskripsi.getText());
            ps.setDouble(3, Double.parseDouble(txtTarget.getText()));
            ps.setString(4, txtTglMulai.getText());
            ps.setString(5, txtTglSelesai.getText());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(admin.this, "Kegiatan Berhasil Ditambahkan!");
            
            bersihkanForm();
            muatDataTabel(); 
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(admin.this, "Gagal Simpan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }  

    public void muatDataTabel() {
        modelTabel.setRowCount(0); 
        try {
            Connection conn = koneksi.configDB();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM kegiatan");

            while (rs.next()) {
                modelTabel.addRow(new Object[]{
                    rs.getString("id_kegiatan"),
                    rs.getString("nama_kegiatan"),
                    rs.getString("target_donasi"),
                    rs.getString("tanggal_mulai"),
                    rs.getString("tanggal_selesai")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(admin.this, "Error memuat data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void updateKegiatan() {
    int barisTerpilih = tabelDonatur.getSelectedRow();
    if (barisTerpilih == -1) {
        JOptionPane.showMessageDialog(admin.this, "Pilih baris yang ingin diedit di tabel!");
        return;
    }
    String id = modelTabel.getValueAt(barisTerpilih, 0).toString();
    try {
        java.sql.Connection conn = koneksi.configDB();
        String sql = "UPDATE kegiatan SET nama_kegiatan=?, deskripsi=?, target_donasi=?, tanggal_mulai=?, tanggal_selesai=? WHERE id_kegiatan=?";
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, txtNama.getText());
        ps.setString(2, txtDeskripsi.getText());
        ps.setDouble(3, Double.parseDouble(txtTarget.getText()));
        ps.setString(4, txtTglMulai.getText());
        ps.setString(5, txtTglSelesai.getText());
        ps.setString(6, id);
        ps.executeUpdate();
        JOptionPane.showMessageDialog(admin.this, "Data Berhasil Diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        muatDataTabel();
        bersihkanForm();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(admin.this, "Gagal Update: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }
    
    public void hapusKegiatan() {
        int barisTerpilih = tabelDonatur.getSelectedRow();
        if (barisTerpilih == -1) {
            JOptionPane.showMessageDialog(admin.this, "Pilih baris yang ingin dihapus!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(admin.this, "Yakin ingin menghapus kegiatan ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String id = modelTabel.getValueAt(barisTerpilih, 0).toString();
            try {
                java.sql.Connection conn = koneksi.configDB();
                String sql = "DELETE FROM kegiatan WHERE id_kegiatan=?";
                java.sql.PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, id);
                
                ps.executeUpdate();
                JOptionPane.showMessageDialog(admin.this, "Kegiatan Berhasil Dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                muatDataTabel();
                bersihkanForm();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(admin.this, "Gagal Hapus: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    protected void tampilkanLaporan() {
        int barisTerpilih = tabelDonatur.getSelectedRow();
        if (barisTerpilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih kegiatan di tabel yang ingin dilihat laporannya!");
            return;
        }
        String idKegiatan = modelTabel.getValueAt(barisTerpilih, 0).toString();
        String namaKegiatan = modelTabel.getValueAt(barisTerpilih, 1).toString();
        new DialogLaporan(this, idKegiatan, namaKegiatan).setVisible(true);
    }

    protected void bersihkanForm() {
        txtNama.setText("");
        txtDeskripsi.setText("");
        txtTarget.setText("");
        txtTglMulai.setText("");
        txtTglSelesai.setText("");
    }

    class DialogLaporan extends JDialog {
        public DialogLaporan(Frame parent, String id, String nama) {
            super(parent, "Laporan Donasi: " + nama, true);
            setSize(600, 500);
            setLocationRelativeTo(parent);
            setLayout(new BorderLayout(0, 0));
            getContentPane().setBackground(new Color(245, 247, 250));
            
            // Header Laporan dengan Gradient
            JPanel headerLaporan = new JPanel(new BorderLayout()) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    GradientPaint gradient = new GradientPaint(0, 0, new Color(100, 180, 255), 
                        getWidth(), 0, new Color(70, 150, 220));
                    g2d.setPaint(gradient);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            };
            headerLaporan.setPreferredSize(new Dimension(600, 80));
            headerLaporan.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
            
            JLabel lblJudul = new JLabel("Laporan Donasi: " + nama);
            lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 20));
            lblJudul.setForeground(Color.WHITE);
            headerLaporan.add(lblJudul, BorderLayout.CENTER);
            add(headerLaporan, BorderLayout.NORTH);
            
            // Panel Laporan
            JPanel contentLaporan = new JPanel(new BorderLayout(0, 12));
            contentLaporan.setBackground(new Color(245, 247, 250));
            contentLaporan.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            
            String[] kolom = {"Nama Donatur", "Jumlah Donasi", "Tanggal", "Metode"};
            DefaultTableModel modelLaporan = new DefaultTableModel(kolom, 0);
            JTable tabelLaporan = new JTable(modelLaporan);
            tabelLaporan.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            tabelLaporan.setRowHeight(26);
            tabelLaporan.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            tabelLaporan.getTableHeader().setBackground(new Color(100, 180, 255));
            tabelLaporan.getTableHeader().setForeground(Color.GRAY);
            
            JScrollPane scrollPane = new JScrollPane(tabelLaporan);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235), 1));
            contentLaporan.add(scrollPane, BorderLayout.CENTER);
            try {
                java.sql.Connection conn = koneksi.configDB();
                String sql = "SELECT u.nama, d.jumlah_donasi, d.tanggal_donasi, d.metode_pembayaran " +
                             "FROM donasi d " +
                             "JOIN users u ON d.id_user = u.id_user " +
                             "WHERE d.id_kegiatan = ?";
                
                java.sql.PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, id);
                java.sql.ResultSet rs = ps.executeQuery();

                double total = 0;
                while (rs.next()) {
                    double jumlah = rs.getDouble("jumlah_donasi");
                    total += jumlah;
                    modelLaporan.addRow(new Object[]{
                        rs.getString("nama"),
                        "Rp " + String.format("%,.0f", jumlah),
                        rs.getString("tanggal_donasi"),
                        rs.getString("metode_pembayaran")
                    });
                }
                JPanel totalPanel = new JPanel(new BorderLayout());
                totalPanel.setBackground(new Color(245, 247, 250));
                totalPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
                
                JPanel totalCard = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2d = (Graphics2D) g;
                        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2d.setColor(new Color(0, 0, 0, 15));
                        g2d.fillRoundRect(2, 2, getWidth()-4, getHeight()-4, 8, 8);
                        g2d.setColor(new Color(76, 175, 80));
                        g2d.fillRoundRect(0, 0, getWidth()-2, getHeight()-2, 8, 8);
                        super.paintComponent(g);
                    }
                };
                totalCard.setLayout(new BorderLayout());
                totalCard.setBackground(new Color(76, 175, 80));
                totalCard.setOpaque(false);
                totalCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
                totalCard.setPreferredSize(new Dimension(600, 60));
                
                JLabel lblTotal = new JLabel("Total Terkumpul: Rp " + String.format("%,.0f", total));
                lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
                lblTotal.setForeground(Color.WHITE);
                lblTotal.setHorizontalAlignment(SwingConstants.CENTER);
                totalCard.add(lblTotal, BorderLayout.CENTER);
                totalPanel.add(totalCard, BorderLayout.CENTER);
                contentLaporan.add(totalPanel, BorderLayout.SOUTH);
                add(contentLaporan, BorderLayout.CENTER);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal memuat laporan: " + e.getMessage());
            }
        }
    }
}