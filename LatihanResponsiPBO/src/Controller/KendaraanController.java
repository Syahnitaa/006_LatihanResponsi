/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.KendaraanView;
import DAO.KendaraanDAO;
import Model.Kendaraan;
import java.util.List;

/**
 *
 * @author hp
 */
public class KendaraanController {
    private KendaraanDAO kendaraanDAO;
    private KendaraanView view;
    
    public KendaraanController(KendaraanView view) {
        this.view = view;
        this.kendaraanDAO = new KendaraanDAO();
    }
    
    public List<Kendaraan> getAllKendaraan() {
        return kendaraanDAO.getAllKendaraan();
    }
    
    public void addKendaraan(Kendaraan k) {
        kendaraanDAO.addKendaraan(k);
    }
    
    public void updateKendaraan(Kendaraan k) {
        kendaraanDAO.updateKendaraan(k);
    }
    
    public void deleteKendaraan(int id) {
        kendaraanDAO.deleteKendaraan(id);
    }
    
    public List<Kendaraan> searchKendaraan(String keyword) {
        if (keyword.isEmpty()) {
            return getAllKendaraan();
        }
        return kendaraanDAO.searchKendaraan(keyword);
    }
}