/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author hp
 */
public class MenuView extends JFrame {
    private String username;
    
    private final Color BG_CREAM = new Color(245, 240, 225);
    private final Color BROWN_DARK = new Color(75, 55, 40);
    private final Color BROWN_MEDIUM = new Color(120, 85, 60);
    
    public MenuView(String username) {
        this.username = username;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("LogistikApp - Menu Utama");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 400);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_CREAM);
        setContentPane(mainPanel);
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(BROWN_DARK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        
        JLabel welcomeLabel = new JLabel("Selamat Datang, " + username);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        welcomeLabel.setForeground(Color.WHITE);
        headerPanel.add(welcomeLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Menu Panel
        JPanel menuPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        menuPanel.setBackground(BG_CREAM);
        menuPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        
        JButton btnKendaraan = new JButton("DATA KENDARAAN");
        JButton btnSopir = new JButton("DATA SOPIR");
        JButton btnLogout = new JButton("LOGOUT");
        
        styleButton(btnKendaraan);
        styleButton(btnSopir);
        styleButton(btnLogout);
        
        menuPanel.add(btnKendaraan);
        menuPanel.add(btnSopir);
        menuPanel.add(btnLogout);
        
        mainPanel.add(menuPanel, BorderLayout.CENTER);
        
        // Event
        btnKendaraan.addActionListener(e -> {
            new KendaraanView().setVisible(true);
        });
        
        btnSopir.addActionListener(e -> {
            new SopirView().setVisible(true);
        });
        
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginView().setVisible(true);
        });
    }
    
    private void styleButton(JButton btn) {
        btn.setBackground(BROWN_MEDIUM);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 42));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(95, 65, 45));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(BROWN_MEDIUM);
            }
        });
    }
}