package com.mycompany.tugas1pbo;

public class Soal3NIMGenap {
    public static void main(String[] args) {
        
        // INPUT: Dua karakter sudah ditentukan, tipe char pakai single quotes
        char karakter1 = 'A';
        char karakter2 = 'B';
        
        // PROSES: Cast char ke int untuk mendapatkan nilai ASCII
        // lalu dijumlahkan dengan operator +
        int nilaiASCII1 = (int) karakter1;  // 'A' = 65
        int nilaiASCII2 = (int) karakter2;  // 'B' = 66
        int hasil = nilaiASCII1 + nilaiASCII2;  // 65 + 66 = 131
        
        // OUTPUT: Mencetak hasil menggunakan println()
        System.out.println("Karakter 1 : " + karakter1 + " = ASCII: " + nilaiASCII1);
        System.out.println("Karakter 2 : " + karakter2 + " = ASCII: " + nilaiASCII2);
        System.out.println("Hasil penjumlahan ASCII 'A' + 'B' = " + hasil);
    }
}