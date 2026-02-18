package com.mycompany.tugas1pbo;

import java.util.Scanner;

public class Soal2NIMGenap {
    public static void main(String[] args) {
        
        // INPUT: Membaca rangking (int) dan status naik kelas (boolean)
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan rangking kamu: ");
        int rangking = sc.nextInt();       // tipe data int
        
        System.out.print("Apakah kamu naik kelas? (true/false): ");
        boolean naikKelas = sc.nextBoolean();  // tipe data boolean
        
        // PROSES: Evaluasi ekspresi logika
        // Operator == (perbandingan) dan && (logika AND)
        boolean dapatHadiah = (rangking == 1) && (naikKelas);
        
        // OUTPUT: Ternary operator sebagai pengganti if-else
        String pesan = dapatHadiah ? "Selamat! Kamu mendapatkan hadiah!" 
                                   : "Maaf, kamu tidak mendapatkan hadiah.";
        System.out.println(pesan);
        System.out.println("Hasil ekspresi (rangking==1) && (naikKelas) = " + dapatHadiah);
    }
}