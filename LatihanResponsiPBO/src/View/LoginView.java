/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.LoginController;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author hp
 */
public class LoginView extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private LoginController controller;
    
    // Warna tema cream-coklat
    private final Color BG_CREAM = new Color(245, 240, 225);
    private final Color CARD_WHITE = new Color(255, 253, 245);
    private final Color BROWN_DARK = new Color(75, 55, 40);
    private final Color BROWN_MEDIUM = new Color(120, 85, 60);
    private final Color BROWN_LIGHT = new Color(210, 195, 170);
    
    public LoginView() {
        controller = new LoginController(this);
        initComponents();
    }
    
    private void initComponents() {
        setTitle("LogistikApp - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_CREAM);
        setContentPane(mainPanel);
        
        // Card panel
        JPanel card = new JPanel();
        card.setBackground(CARD_WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BROWN_LIGHT),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        card.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        JLabel titleLabel = new JLabel("LOGIN SISTEM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(BROWN_DARK);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);  
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(titleLabel, gbc);
        
        JLabel subtitleLabel = new JLabel("Sistem Manajemen Nita");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(BROWN_DARK);
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 1;
        card.add(subtitleLabel, gbc);
        
        gbc.gridy = 2;
        card.add(Box.createVerticalStrut(20), gbc);
        
        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userLabel.setForeground(BROWN_DARK);
        gbc.gridy = 3;
        card.add(userLabel, gbc);
        
        usernameField = new JTextField(15);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BROWN_LIGHT),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridy = 4;
        card.add(usernameField, gbc);
        
        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        passLabel.setForeground(BROWN_DARK);
        gbc.gridy = 5;
        card.add(passLabel, gbc);
        
        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BROWN_LIGHT),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridy = 6;
        card.add(passwordField, gbc);
        
        // Login Button
        loginButton = new JButton("LOGIN");
        loginButton.setBackground(BROWN_MEDIUM);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(95, 65, 45));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(BROWN_MEDIUM);
            }
        });
        
        gbc.gridy = 7;
        gbc.insets = new Insets(25, 8, 8, 8);
        card.add(loginButton, gbc);
        
        mainPanel.add(card);
        
        loginButton.addActionListener(e -> controller.login());
        getRootPane().setDefaultButton(loginButton);
    }
    
    public String getUsername() {
        return usernameField.getText();
    }
    
    public String getPassword() {
        return new String(passwordField.getPassword());
    }
    
    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
    
    public void onLoginSuccess(String username) {
        new MenuView(username).setVisible(true);
        dispose();
    }
}