/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import dao.MahasiswaDAO;
import model.MahasiswaModel;
import java.util.List;

/**
 *
 * @author Fadiah
 */
public class MahasiswaService {
    private MahasiswaDAO mahasiswaDAO;
    
    // Constructor kosong wajib ada untuk Spring
    public MahasiswaService() {
    }

    // Setter untuk Dependency Injection via Spring
    public void setMahasiswaDAO(MahasiswaDAO mahasiswaDAO) {
        this.mahasiswaDAO = mahasiswaDAO;
    }

    public void simpan(MahasiswaModel mahasiswa){
        mahasiswaDAO.simpan(mahasiswa);
    }
    public List<MahasiswaModel>getAll(){
        return mahasiswaDAO.getAll();
    }
    public void update(MahasiswaModel mahasiswa){
        mahasiswaDAO.update(mahasiswa);
    }
    public void hapus(int id){
        mahasiswaDAO.hapus(id);
    }
}
