/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg212_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
public class LayananVIP extends Pengiriman implements LayananPremium {
    public LayananVIP(String resi, Alamat tujuan, double berat) throws DataTidakValidException {
        super(resi, tujuan, berat);
    }

    @Override
    public String getEstimasiWaktu() {
        return "Estimasi 3 Hari Sampai";
    }

    @Override
    public double hitungTotalBiaya() {
        return getBerat() * 20000;
    }
}
