/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bioskop;

import java.util.Scanner;

/**
 *
 * @author M S I
 */
public class Bioskop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double totalPendapatan = 0;
        char ulang;

        do {
            System.out.println("Kasir bioskop");
            System.out.println("1. Reguler");
            System.out.println("2. Premiere");
            System.out.println("3. Keluar");
            System.out.print("Pilih Menu: ");
            int menu = input.nextInt();
            input.nextLine();

            if (menu == 3) break;

            System.out.print("Masukkan Judul Film: ");
            String judul = input.nextLine();

            System.out.print("Jumlah Tiket: ");
            int qty = input.nextInt();
            input.nextLine();

            System.out.print("Hari (Weekday/Weekend): ");
            String hari = input.nextLine();

            System.out.print("Input harga manual? (y/n): ");
            char manual = input.next().charAt(0);

            double harga;
            if (manual == 'y' || manual == 'Y') {
                System.out.print("masukan harga tiket: ");
                harga = input.nextDouble();
            } else {
                harga = (menu == 1) ? 40000 : 60000;
            }

            Film film;
            if (menu == 1) {
                film = new Film(judul, "2D", harga);
            } else {
                film = new Premiere(judul, "3D", harga);
            }

            double total = film.hitungBiaya(qty, hari);

            System.out.print("Beli camilan? (y/n): ");
            char beli = input.next().charAt(0);

            while (beli == 'y' || beli == 'Y') {
                System.out.println("daftar menu cemilan");
                System.out.println("1. kentang stick (35rb)");
                System.out.println("2. Popcorn (45rb)");
                System.out.println("3. Aqua (25rb)");
                System.out.print("Pilih Menu (1-3): ");
                int pilih = input.nextInt();

                Cemilan c = null;
                switch (pilih) {
                    case 1: c = new Cemilan("kentang stick", 35000); break;
                    case 2: c = new Cemilan("Popcorn", 45000); break;
                    case 3: c = new Cemilan("Aqua", 25000); break;
                }

                if (c != null) {
                    total += c.getHargaSnack();
                    c.tampilkanCemilan();
                }

                System.out.print("Tambah jajan lainnya? (y/n): ");
                beli = input.next().charAt(0);
            }

            System.out.println("struk pembayaran");
            System.out.println("Judul: " + judul + " | Total: Rp " + total);

            totalPendapatan += total;

            System.out.print("Ada transaksi lagi? (y/n): ");
            ulang = input.next().charAt(0);
            System.out.println();

        } while (ulang == 'y' || ulang == 'Y');

        System.out.println("total pendapatan bioskop: Rp " + totalPendapatan);
    }
}

