package pkg212_kuis_pbo_e;

public abstract class Pengiriman {
    private String resi;
    private Alamat tujuan;
    private double berat;

    public Pengiriman(String resi, Alamat tujuan, double berat) throws DataTidakValidException {
        if (berat <= 0) {
            throw new DataTidakValidException("Berat paket harus lebih dari 0 !!");
        }
        if (!resi.startsWith("EXP")) {
            throw new DataTidakValidException("Nomor resi harus diawali dengan 'EXP' !! Silahkan input kembali");
        }
        this.resi = resi; 
        this.tujuan = tujuan; 
        this.berat = berat;
    }

    public String getResi() {
        return resi;
    }

    public Alamat getTujuan() {
        return tujuan;
    }

    public double getBerat() {
        return berat;
    }
    public abstract double hitungTotalBiaya();
}
