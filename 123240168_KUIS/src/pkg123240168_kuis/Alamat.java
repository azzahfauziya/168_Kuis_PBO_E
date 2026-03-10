/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240168_kuis;

/**
 *
 * @author Lab Informatika
 */
public class Alamat {
    private String namaJalan;
    private String namaKota;
    private String kodePos;
    
    public Alamat(String namaJalan, String namaKota, String kodePos){
        this.namaJalan =  namaJalan;
        this.namaKota = namaKota;
        this.kodePos = kodePos;
    }
    
    public String getInfoAlamat(){
        return namaJalan + ", " + namaKota + ", " + kodePos;
    }
}
