/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.LoginView;
import DAO.UserDAO;

/**
 *
 * @author hp
 */
public class LoginController {
    private LoginView view;
    private UserDAO userDAO;
    
    public LoginController(LoginView view) {
        this.view = view;
        this.userDAO = new UserDAO();
    }
    
    public void login() {
        String username = view.getUsername();
        String password = view.getPassword();
        
        // Validasi field kosong
        if (username.isEmpty() || password.isEmpty()) {
            view.showMessage("Username dan password tidak boleh kosong!");
            return;
        }
        
        // Validasi ke database
        if (userDAO.validateUser(username, password)) {
            view.onLoginSuccess(username);
        } else {
            view.showMessage("Username atau password salah!");
        }
    }
}