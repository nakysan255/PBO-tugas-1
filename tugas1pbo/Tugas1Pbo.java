package com.mycompany.tugas1pbo;

import java.util.Scanner;

public class Tugas1Pbo {
    public static void main(String[] args) {
        
        // INPUT: Membuat objek Scanner untuk membaca inputan user
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan bilangan 1: ");
        float a = sc.nextFloat();  // nextFloat() membaca tipe data float
        
        System.out.print("Masukkan bilangan 2: ");
        float b = sc.nextFloat();
        
        System.out.print("Masukkan bilangan 3: ");
        float c = sc.nextFloat();
        
        // PROSES: Menghitung 4 operasi aritmatika
        float tambah = a + b + c;  // operator +
        float kurang = a - b - c;  // operator -
        float kali   = a * b * c;  // operator *
        float bagi   = a / b / c;  // operator /
        
        // OUTPUT: Mencetak hasil ke layar
        System.out.println("Hasil Penjumlahan : " + tambah);
        System.out.println("Hasil Pengurangan : " + kurang);
        System.out.println("Hasil Perkalian   : " + kali);
        System.out.println("Hasil Pembagian   : " + bagi);
    }
}