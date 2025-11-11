package model;

public class Barang {
    
    private String namaBarang;
    private int stokBarang;
    private double hargaBarang;
    private String tanggal;
    
    public Barang (String namaBarang, int stokBarang, double hargaBarang, String tanggal){
        this.namaBarang = namaBarang;
        this.stokBarang = stokBarang;
        this.hargaBarang = hargaBarang;
        this.tanggal = tanggal;
    }
    
    public void setNamaBarang(String namaBarang){
        this.namaBarang = namaBarang;
    }
    
    public String getNamaBarang(){
        return namaBarang;
    }
    
    public void setStokBarang(int stokBarang){
        this.stokBarang = stokBarang;
    }
    
    public int getStokBarang(){
        return stokBarang;
    }
    
    public void setHargaBarang(double hargaBarang){
        this.hargaBarang = hargaBarang;
    }
    
    public double getHargaBarang(){
        return hargaBarang;
    }
    
    public void setTanggal(String tanggal){
        this.tanggal = tanggal;
    }
    
    public String getTanggal(){
        return tanggal;
    }
}
