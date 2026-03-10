/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240168_kuis;

/**
 *
 * @author Lab Informatika
 */
public abstract class Pengiriman {
    protected String resi;
    protected Alamat tujuan;
    protected double beratPaket;
    
    public Pengiriman(String resi, Alamat tujuan, double beratPaket) throws DataTidakValidException {
        if (beratPaket <= 0) {
            throw new DataTidakValidException("Berat paket tidak boleh kurang dari sama dengan nol");    
        }
        if (!resi.startsWith("EXP")) {
            throw new DataTidakValidException("Nomor resi harus diawali 'EXP'");
        }
        
        this.resi = resi;
        this.beratPaket = beratPaket;
        this.tujuan = tujuan;
    }
    
    public abstract double hitungHarga();
    
    public String getResi(){
        return resi;
    }
    
    public Alamat getTujuan(){
        return tujuan;
    }
}
