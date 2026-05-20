package Praktikum_2;

public class Beasiswa extends Mahasiswa {
    private double diskon = 0.85;

    public void setData(double diskon) {
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    @Override
    public void jumlahukt() {
        tampilkanData();
        System.out.println("Jumlah potongan: Rp." + (ukt * diskon));
        System.out.println("Jumlah yang dibayar: Rp." + (ukt - (ukt * diskon)));
    }
}