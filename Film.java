/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bioskop;

/**
 *
 * @author M S I
 */
public class Film {
    protected String judulFilm;
    protected String jenisTayangan;
    protected double hargaTiketDasar;
 
    public Film(String judulFilm, String jenisTayangan, double hargaTiketDasar) {
        this.judulFilm = judulFilm;
        this.jenisTayangan = jenisTayangan;
        this.hargaTiketDasar = hargaTiketDasar;
    }
 
    public Film(String judulFilm) {
        this.judulFilm = judulFilm;
        this.jenisTayangan = "2D";
        this.hargaTiketDasar = 40000;
    }
 
    public double hitungBiaya(int qty) {
        return hargaTiketDasar * qty;
    }

    public double hitungBiaya(int qty, String hari) {
        double total = hargaTiketDasar * qty;
        if (hari.equalsIgnoreCase("Weekend")) {
            total += 5000 * qty;
        }
        return total;
    }

    public void tampilkanData() {
        System.out.println("Judul Film : " + judulFilm);
        System.out.println("Jenis      : " + jenisTayangan);
        System.out.println("Harga      : Rp " + hargaTiketDasar);
    }
}


    
