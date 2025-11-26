package com.mycompany.kasirtokokosmetik;

import java.util.Scanner;

public class KasirTokoKosmetik {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalBelanja = 0;
        char lagi = 0;

        System.out.println("=== Toko Kosmetik ===");

        do {
            System.out.println("\nDaftar Barang:");
            System.out.println("1. Lip Tiont  - Rp55000");
            System.out.println("2. Cushion  - Rp120000");
            System.out.println("3. Skin Tint   - Rp200000");
            System.out.println("4. Two Way Cake   - Rp89000");
            System.out.println("5. Lip Balm   - Rp25000");
            System.out.print("Pilih barang (1-5): ");
            int pilih = input.nextInt();

            int harga = 0;
            switch (pilih) {
                case 1 -> harga = 55000;
                case 2 -> harga = 120000;
                case 3 -> harga = 200000;
                case 4 -> harga = 89000;
                case 5 -> harga = 25000;
                default -> {
                    System.out.println("Pilihan tidak valid!");
                    continue;
                }
            }

            System.out.print("Masukkan jumlah barang: ");
            int jumlah = input.nextInt();

            int total;
            total = harga * jumlah;
            totalBelanja += total;

            System.out.println("Subtotal: Rp" + total);

            System.out.print("Ingin belanja lagi i?: ");
            lagi = input.next().charAt(0);

        } while (lagi == 'i' || lagi == 'I');

        double diskon = 0;
        if (totalBelanja >= 100000) {
            diskon = 0.12;
        } else if (totalBelanja >= 50000) {
            diskon = 0.06;
        }

        double totalBayar = totalBelanja - (totalBelanja * diskon);

        System.out.println("\n=== Struk Pembayaran ===");
        System.out.println("Total Belanja : Rp" + totalBelanja);
        System.out.println("Diskon        : " + (diskon * 100) + "%");
        System.out.println("Total Bayar   : Rp" + totalBayar);
        System.out.print("Uang Bayar    : Rp");
        double bayar = input.nextDouble();
        double kembalian = bayar - totalBayar;

        System.out.println("Kembalian     : Rp" + kembalian);
        System.out.println("\n=== Terima Kasih Telah Berbelanja! ===");

        input.close();
    }
}

