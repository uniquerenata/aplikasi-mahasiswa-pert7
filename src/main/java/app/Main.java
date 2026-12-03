/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import view.MahasiswaView;
import controller.MahasiswaController;

/**
 *
 * @author Fadiah
 */
public class Main {
    public static void main(String[] args){
        MahasiswaView view = new MahasiswaView();
        
        new MahasiswaController(view);
        
        view.tampilkan();
    }
}
