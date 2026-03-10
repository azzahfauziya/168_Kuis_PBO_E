/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240168_kuis;

/**
 *
 * @author Lab Informatika
 */
public class LayananReguler extends Pengiriman{
    public LayananReguler (String resi, Alamat tujuan, double beratPaket)throws DataTidakValidException {
        super(resi, tujuan, beratPaket);
    }
    
    @Override
    public double hitungHarga() {
        return beratPaket*10000;
    }
}
