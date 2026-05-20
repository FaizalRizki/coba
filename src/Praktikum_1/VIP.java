package Praktikum_1;

public class VIP extends Mahasiswa {
    protected double tambahan = 1.3;
    
    @Override
    public void jumlahukt(){
        tampilkanData();
        System.out.println("Tambahan VIP : " + ((ukt * tambahan) - ukt));
        System.out.println("Jumlah Ukt yang dibayar : Rp." + (ukt * tambahan));
    }
}
