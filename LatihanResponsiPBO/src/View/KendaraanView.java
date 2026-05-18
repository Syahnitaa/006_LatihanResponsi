/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.KendaraanController;
import Model.Kendaraan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

/**
 *
 * @author hp
 */
public class KendaraanView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton btnTambah, btnEdit, btnHapus, btnKembali, btnCari, btnRefresh;
    private JLabel statusLabel;
    private KendaraanController controller;
    
    // Tema cream-coklat
    private final Color BG_CREAM = new Color(245, 240, 225);
    private final Color CARD_WHITE = new Color(255, 253, 245);
    private final Color BROWN_DARK = new Color(75, 55, 40);
    private final Color BROWN_MEDIUM = new Color(120, 85, 60);
    private final Color BROWN_LIGHT = new Color(210, 195, 170);
    private final Color HEADER_TABLE = new Color(140, 105, 80);
    private final Color BTN_TAMBAH = new Color(70, 100, 65);
    private final Color BTN_EDIT = new Color(190, 130, 55);
    private final Color BTN_HAPUS = new Color(170, 75, 65);
    private final Color BTN_KEMBALI = new Color(100, 100, 100);
    
    public KendaraanView() {
        controller = new KendaraanController(this);
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setTitle("Data Kendaraan");
        setSize(950, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_CREAM);
        setContentPane(mainPanel);
        
        // ========== HEADER ==========
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(BROWN_DARK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel titleLabel = new JLabel("DATA KENDARAAN");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // ========== PANEL SEARCH ==========
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(CARD_WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        searchPanel.add(new JLabel("Cari (Plat/Merk):"));
        searchField = new JTextField(20);
        searchField.setBorder(BorderFactory.createLineBorder(BROWN_LIGHT));
        btnCari = new JButton("CARI");
        btnRefresh = new JButton("REFRESH");
        
        styleButton(btnCari, BROWN_MEDIUM);
        styleButton(btnRefresh, new Color(100, 100, 100));
        
        searchPanel.add(searchField);
        searchPanel.add(btnCari);
        searchPanel.add(btnRefresh);
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        
        // ========== TABLE ==========
        String[] columns = {"ID", "Plat Nomor", "Jenis Kendaraan", "Merk"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(tableModel);
        styleTable(table);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // ========== PANEL BAWAH (4 TOMBOL: TAMBAH, EDIT, HAPUS, KEMBALI) ==========
        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBackground(CARD_WHITE);
        panelBawah.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        panelTombol.setBackground(CARD_WHITE);
        
        btnTambah = new JButton("TAMBAH");
        btnEdit = new JButton("EDIT");
        btnHapus = new JButton("HAPUS");
        btnKembali = new JButton("KEMBALI");
        
        styleButton(btnTambah, BTN_TAMBAH);
        styleButton(btnEdit, BTN_EDIT);
        styleButton(btnHapus, BTN_HAPUS);
        styleButton(btnKembali, BTN_KEMBALI);
        
        panelTombol.add(btnTambah);
        panelTombol.add(btnEdit);
        panelTombol.add(btnHapus);
        panelTombol.add(btnKembali);
        
        JPanel panelStatus = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelStatus.setBackground(CARD_WHITE);
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(BROWN_DARK);
        panelStatus.add(statusLabel);
        
        panelBawah.add(panelTombol, BorderLayout.CENTER);
        panelBawah.add(panelStatus, BorderLayout.SOUTH);
        
        mainPanel.add(panelBawah, BorderLayout.SOUTH);
        
        // ========== ACTION LISTENER ==========
        
        // TAMBAH
        btnTambah.addActionListener(e -> showTambahDialog());
        
        // EDIT
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            String plat = (String) tableModel.getValueAt(row, 1);
            String jenis = (String) tableModel.getValueAt(row, 2);
            String merk = (String) tableModel.getValueAt(row, 3);
            showEditDialog(new Kendaraan(id, plat, jenis, merk));
        });
        
        // HAPUS
        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Yakin ingin menghapus data ini?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                controller.deleteKendaraan(id);
                loadData();
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
            }
        });
        
        // KEMBALI KE MENU
        btnKembali.addActionListener(e -> {
            dispose();
        });
        
        // CARI
        btnCari.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            List<Kendaraan> list = controller.searchKendaraan(keyword);
            tableModel.setRowCount(0);
            for (Kendaraan k : list) {
                tableModel.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
            }
            statusLabel.setText("Hasil pencarian: " + list.size() + " data");
        });
        
        // REFRESH
        btnRefresh.addActionListener(e -> {
            searchField.setText("");
            loadData();
        });
    }
    
    private void styleButton(JButton btn, Color bgColor) {
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 35));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });
    }
    
    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(10, 5));
        
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(HEADER_TABLE);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? CARD_WHITE : new Color(250, 247, 240));
                    c.setForeground(BROWN_DARK);
                } else {
                    c.setBackground(BROWN_MEDIUM);
                    c.setForeground(Color.WHITE);
                }
                setHorizontalAlignment(col == 0 ? JLabel.CENTER : JLabel.LEFT);
                return c;
            }
        });
    }
    
    private void showTambahDialog() {
        JDialog dialog = new JDialog(this, "TAMBAH KENDARAAN", true);
        dialog.setSize(400, 320);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel platLabel = new JLabel("Plat Nomor:");
        JTextField platField = new JTextField(15);
        JLabel jenisLabel = new JLabel("Jenis Kendaraan:");
        JComboBox<String> jenisCombo = new JComboBox<>(new String[]{"Truk", "Pick-up", "Van"});
        JLabel merkLabel = new JLabel("Merk:");
        JTextField merkField = new JTextField(15);
        JButton saveBtn = new JButton("SIMPAN");
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(platLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(platField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(jenisLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(jenisCombo, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(merkLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(merkField, gbc);
        
        styleButton(saveBtn, BROWN_MEDIUM);
        
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(CARD_WHITE);
        btnPanel.add(saveBtn);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        
        saveBtn.addActionListener(e -> {
            String plat = platField.getText().trim();
            String jenis = (String) jenisCombo.getSelectedItem();
            String merk = merkField.getText().trim();
            
            if (plat.isEmpty() || merk.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field harus diisi!");
                return;
            }
            
            Kendaraan baru = new Kendaraan(0, plat, jenis, merk);
            controller.addKendaraan(baru);
            dialog.dispose();
            loadData();
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
        });
        
        dialog.setVisible(true);
    }
    
    private void showEditDialog(Kendaraan k) {
        JDialog dialog = new JDialog(this, "EDIT KENDARAAN", true);
        dialog.setSize(400, 320);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel platLabel = new JLabel("Plat Nomor:");
        JTextField platField = new JTextField(15);
        platField.setText(k.getPlatNomor());
        
        JLabel jenisLabel = new JLabel("Jenis Kendaraan:");
        JComboBox<String> jenisCombo = new JComboBox<>(new String[]{"Truk", "Pick-up", "Van"});
        jenisCombo.setSelectedItem(k.getJenis());
        
        JLabel merkLabel = new JLabel("Merk:");
        JTextField merkField = new JTextField(15);
        merkField.setText(k.getMerk());
        
        JButton updateBtn = new JButton("UPDATE");
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(platLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(platField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(jenisLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(jenisCombo, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(merkLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(merkField, gbc);
        
        styleButton(updateBtn, BROWN_MEDIUM);
        
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(CARD_WHITE);
        btnPanel.add(updateBtn);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        
        updateBtn.addActionListener(e -> {
            String plat = platField.getText().trim();
            String jenis = (String) jenisCombo.getSelectedItem();
            String merk = merkField.getText().trim();
            
            if (plat.isEmpty() || merk.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field harus diisi!");
                return;
            }
            
            k.setPlatNomor(plat);
            k.setJenis(jenis);
            k.setMerk(merk);
            controller.updateKendaraan(k);
            dialog.dispose();
            loadData();
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
        });
        
        dialog.setVisible(true);
    }
    
    public void loadData() {
        List<Kendaraan> list = controller.getAllKendaraan();
        tableModel.setRowCount(0);
        for (Kendaraan k : list) {
            tableModel.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
        }
        statusLabel.setText("Total data: " + list.size() + " kendaraan");
    }
}