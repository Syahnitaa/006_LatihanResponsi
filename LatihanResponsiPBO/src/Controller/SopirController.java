/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.SopirView;
import DAO.SopirDAO;
import Model.Sopir;
import java.util.List;

/**
 *
 * @author hp
 */
public class SopirController {
    private SopirDAO sopirDAO;
    private SopirView view;
    
    public SopirController(SopirView view) {
        this.view = view;
        this.sopirDAO = new SopirDAO();
    }
    
    public List<Sopir> getAllSopir() {
        return sopirDAO.getAllSopir();
    }
    
    public void addSopir(Sopir s) {
        sopirDAO.addSopir(s);
    }
    
    public void updateSopir(Sopir s) {
        sopirDAO.updateSopir(s);
    }
    
    public void deleteSopir(int id) {
        sopirDAO.deleteSopir(id);
    }
    
    public List<Sopir> searchSopir(String keyword) {
        if (keyword.isEmpty()) {
            return getAllSopir();
        }
        return sopirDAO.searchSopir(keyword);
    }
}