/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bioskop;

/**
 *
 * @author M S I
 */
public class Cemilan {
     private String namaSnack;
    private double hargaSnack;

    public Cemilan(String namaSnack, double hargaSnack) {
        this.namaSnack = namaSnack;
        this.hargaSnack = hargaSnack;
    }

    public String getNamaSnack() {
        return namaSnack;
    }

    public double getHargaSnack() {
        return hargaSnack;
    }

    public void tampilkanCemilan() {
        System.out.println("Berhasil menambahkan: " + namaSnack);
    }
}


    

