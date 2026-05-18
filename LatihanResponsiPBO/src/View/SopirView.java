/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.SopirController;
import Model.Sopir;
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
public class SopirView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton btnTambah, btnEdit, btnHapus, btnKembali, btnCari, btnRefresh;
    private JLabel statusLabel;
    private SopirController controller;
    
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
    
    public SopirView() {
        controller = new SopirController(this);
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setTitle("Data Sopir");
        setSize(950, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_CREAM);
        setContentPane(mainPanel);
        
        // HEADER
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(BROWN_DARK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel titleLabel = new JLabel("DATA SOPIR");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(CARD_WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        searchPanel.add(new JLabel("Cari (Nama/No SIM):"));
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
        
        // TABLE
        String[] columns = {"ID", "Nama Sopir", "No SIM", "No HP"};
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
        
        // PANEL BAWAH (4 TOMBOL: TAMBAH, EDIT, HAPUS, KEMBALI)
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
        
        // ACTION LISTENER
        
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
            String nama = (String) tableModel.getValueAt(row, 1);
            String noSim = (String) tableModel.getValueAt(row, 2);
            String noHp = (String) tableModel.getValueAt(row, 3);
            showEditDialog(new Sopir(id, nama, noSim, noHp));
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
                controller.deleteSopir(id);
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
            List<Sopir> list = controller.searchSopir(keyword);
            tableModel.setRowCount(0);
            for (Sopir s : list) {
                tableModel.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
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
        JDialog dialog = new JDialog(this, "TAMBAH SOPIR", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel namaLabel = new JLabel("Nama Sopir:");
        JTextField namaField = new JTextField(15);
        JLabel simLabel = new JLabel("No SIM:");
        JTextField simField = new JTextField(15);
        JLabel hpLabel = new JLabel("No HP:");
        JTextField hpField = new JTextField(15);
        JButton saveBtn = new JButton("SIMPAN");
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(namaLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(namaField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(simLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(simField, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(hpLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(hpField, gbc);
        
        styleButton(saveBtn, BROWN_MEDIUM);
        
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(CARD_WHITE);
        btnPanel.add(saveBtn);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        
        saveBtn.addActionListener(e -> {
            String nama = namaField.getText().trim();
            String noSim = simField.getText().trim();
            String noHp = hpField.getText().trim();
            
            if (nama.isEmpty() || noSim.isEmpty() || noHp.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field harus diisi!");
                return;
            }
            
            Sopir baru = new Sopir(0, nama, noSim, noHp);
            controller.addSopir(baru);
            dialog.dispose();
            loadData();
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
        });
        
        dialog.setVisible(true);
    }
    
    private void showEditDialog(Sopir s) {
        JDialog dialog = new JDialog(this, "EDIT SOPIR", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel namaLabel = new JLabel("Nama Sopir:");
        JTextField namaField = new JTextField(15);
        namaField.setText(s.getNama());
        
        JLabel simLabel = new JLabel("No SIM:");
        JTextField simField = new JTextField(15);
        simField.setText(s.getNoSim());
        
        JLabel hpLabel = new JLabel("No HP:");
        JTextField hpField = new JTextField(15);
        hpField.setText(s.getNoHp());
        
        JButton updateBtn = new JButton("UPDATE");
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(namaLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(namaField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(simLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(simField, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(hpLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(hpField, gbc);
        
        styleButton(updateBtn, BROWN_MEDIUM);
        
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(CARD_WHITE);
        btnPanel.add(updateBtn);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        
        updateBtn.addActionListener(e -> {
            String nama = namaField.getText().trim();
            String noSim = simField.getText().trim();
            String noHp = hpField.getText().trim();
            
            if (nama.isEmpty() || noSim.isEmpty() || noHp.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field harus diisi!");
                return;
            }
            
            s.setNama(nama);
            s.setNoSim(noSim);
            s.setNoHp(noHp);
            controller.updateSopir(s);
            dialog.dispose();
            loadData();
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
        });
        
        dialog.setVisible(true);
    }
    
    public void loadData() {
        List<Sopir> list = controller.getAllSopir();
        tableModel.setRowCount(0);
        for (Sopir s : list) {
            tableModel.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
        }
        statusLabel.setText("Total data: " + list.size() + " sopir");
    }
}