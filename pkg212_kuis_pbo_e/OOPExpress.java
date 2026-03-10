/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg212_kuis_pbo_e;
import java.util.Scanner;

/**
 *
 * @author Lab Informatika
 */
public class OOPExpress {
    public static void main(String[] args) {
        Pengiriman[] antrean = new Pengiriman[100];
        int jumlah = 0;
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== OOP Express - Sistem Kasir ===");
            System.out.println("1. Pengiriman Reguler");
            System.out.println("2. Pengiriman VIP");
            System.out.println("3. Pengiriman Instan");
            System.out.println("0. Akhiri Sesi Pengiriman");
            System.out.print("Pilihan: ");
            String pilihan = sc.nextLine();

            if(pilihan.equals("0"))
                break;

            try {
                System.out.print("Input Nomor Resi: ");
                String resi = sc.nextLine();
                System.out.print("Input Jalan: ");
                String jalan = sc.nextLine();
                System.out.print("Input Kota: ");
                String kota = sc.nextLine();
                System.out.print("Input Kode Pos: ");
                String kodePos = sc.nextLine();

                System.out.print("Berat (kg): ");
                double berat = Double.parseDouble(sc.nextLine());

                Alamat tujuan = new Alamat(jalan, kota, kodePos);
                Pengiriman p;

                if (pilihan.equals("1")) {
                    p = new LayananReguler(resi, tujuan, berat);
                } else if (pilihan.equals("2")) {
                    p = new LayananVIP(resi, tujuan, berat);
                } else if (pilihan.equals("3")) {
                    p = new LayananInstan(resi, tujuan, berat);
                } else {
                    System.out.println("Pilihan tidak valid !");
                    continue;
                }

                antrean[jumlah++] = p;
                System.out.println("Paket berhasil ditambahkan !!");

            } catch (DataTidakValidException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("ERROR: Input tidak valid - " + e.getMessage());
            }
        }

        System.out.println("\n========== REKAP PAKET ==========");
        for (int i = 0; i < jumlah; i++) {
            System.out.println("Resi     : " + antrean[i].getResi());
            System.out.println("Alamat   : " + antrean[i].getTujuan().getAlamatLengkap());
            System.out.println("Total    : Rp" + (long) antrean[i].hitungTotalBiaya());
            System.out.println("----------------------------------");
        }
        System.out.println("Total Paket: " + jumlah);
    }
}
