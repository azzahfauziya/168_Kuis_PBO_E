/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240168_kuis;

/**
 *
 * @author Lab Informatika
 */
public class LayananInstan extends Pengiriman implements LayananPrioritas{
    public LayananInstan (String resi, Alamat tujuan, double beratPaket)throws DataTidakValidException {
        super(resi, tujuan, beratPaket);
    }
    
    @Override
    public double hitungHarga() {
        return beratPaket*30000;
    }
    
    @Override
    public String getFasilitas(){
        return "Estimasi waktu : 1 hari sampai";
    }
}
