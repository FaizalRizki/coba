package Praktikum_2;

public abstract class Mahasiswa {
    protected String nama;
    protected String nim;
    protected double ukt;
    
    public void setData(String nama, String nim, double ukt){
        this.nama = nama;
        this.nim = nim;
        this.ukt = ukt;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getNim(){
        return nim;
    }
    
    public void tampilkanData (){
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);
    }
    
    public abstract void jumlahukt();
}
