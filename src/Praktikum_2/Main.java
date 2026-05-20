package Praktikum_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner input = new Scanner (System.in);
        Mahasiswa m;
        
        System.out.println("===Mahasiswa===");
        System.out.println("1. Reguler");
        System.out.println("2. Beasiswa");
        System.out.println("===============");
        System.out.println("Pilih : ");
        int pilih = input.nextInt();
        input.nextLine();
        
        System.out.println("NIM : ");
        String nim = input.nextLine();
        
        System.out.println("Nama : ");
        String nama = input.nextLine();
        
        System.out.println("Ukt : ");
        double ukt = input.nextDouble();
        
        if (pilih == 1){
            m = new Reguler();
        } else {
            m = new Beasiswa();
        }
        
        m.setData(nama, nim, ukt);
        System.out.println("\n====");
        m.jumlahukt();
    }
    
}
