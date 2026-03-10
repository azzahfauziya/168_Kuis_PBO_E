/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg123240168_kuis;

import javax.swing.text.html.HTML;
import javax.tools.JavaFileManager;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       Pengiriman[] pengiriman = new Pengiriman[100];
       int jumlahSukses = 0;
       boolean isRunning = true;
       
        System.out.println("=== OOP Express ===");
        while (isRunning && jumlahSukses < 100) {            
            System.out.println("-- input layanan ke-" + (jumlahSukses +1) +" --");
            try {
                System.out.print("Nomor Resi (awali dengan 'EXP') : ");
                String resi = input.nextLine();
                
                System.out.println("\n-- ALamat tujuan --");
                System.out.print("Nama Jalan    : ");
                String namaJalan = input.nextLine();
                
                System.out.print("Nama Kota     : ");
                String namaKota = input.nextLine();
                
                System.out.print("Kode Pos      : ");
                String kodePos = input.nextLine();
                
                System.out.print("\n\nBerat Paket                   : ");
                double beratPaket = input.nextDouble();
                
                System.out.print("Pilih Layanan(1. reg/2.VIP/3.ins) : ");
                int layanan = input.nextInt();
                
                Alamat tujuan = new Alamat(namaJalan, namaKota, kodePos);
                
                if (layanan == 1) {
                    pengiriman[jumlahSukses] = new LayananReguler(resi, tujuan, beratPaket);
                }else if (layanan == 2) {
                    pengiriman[jumlahSukses] = new LayananVIP(resi, tujuan, beratPaket);
                }else if (layanan == 3) {
                    pengiriman[jumlahSukses] = new LayananInstan(resi, tujuan, beratPaket);
                }else {
                    throw new DataTidakValidException("Pilihan layanan paket tidak tersedia");
                }
                
                jumlahSukses++;
                System.out.println("Data paket berhasil diproses");
            } catch (DataTidakValidException e) {
                System.out.println("\n[DITOLAK] " + e.getMessage());
            }catch (InputMismatchException e) {
                System.out.println("\n[ERROR SISTEM] input berat dan pilihan layanan harus berupa angka");
                input.nextLine();
            }catch (Exception e) {
                System.out.println("\n[FATAL] Kesalahan sistem tak terduga");
                input.nextLine();
            }
            
            input.nextLine();
            System.out.print("Input data pengiriman lain? (y/n) : ");
            if (input.nextLine().equalsIgnoreCase("n")) {
                isRunning = false;
            }
        }
        
        System.out.println("=== Rekap Data Pengiriman Paket ===");
        if (jumlahSukses == 0) {
            System.out.println("Belum ada input data pengiriman paket");
        } else {
            for (int i = 0; i < jumlahSukses; i++) {
                Pengiriman p = pengiriman[i];
                System.out.println("Nomor Resi : " + p.getResi());
                System.out.println("Alamat Tujuan : " + p.getTujuan().getInfoAlamat());
                System.out.println("Total Harga : Rp " + p.hitungHarga());
                
                if (p instanceof LayananPrioritas) {
                    LayananPrioritas fasilitas = (LayananPrioritas) p;
                    System.out.println(fasilitas.getFasilitas());
                }
                System.out.println("\n---------------------------------------");
                System.out.println("Sesi berakhir.");
                input.close();
            }
        }
    }
}
