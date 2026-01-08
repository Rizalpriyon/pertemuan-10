/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bioskop;

/**
 *
 * @author M S I
 */
public class Premiere extends Film {
    private double biayaLayanan = 15000;

    public Premiere(String judulFilm, String jenisTayangan, double hargaTiketDasar) {
        super(judulFilm, jenisTayangan, hargaTiketDasar);
    }
 
    public double hitungBiaya(int qty) {
        return (hargaTiketDasar * qty) + biayaLayanan;
    }
}

