package latihan;

public class Costume {

    public String namaKostum;
    public double hargaPerHari;
    public int hari;

    public Costume(String namaKostum, double hargaPerHari) {
        this.namaKostum = namaKostum;
        this.hargaPerHari = hargaPerHari;
    }

    
    public String getNamaKostum() {
        return namaKostum;
    }

    public double getHargaPerHari() {
        return hargaPerHari;
    }

    public int getHari() {
        return hari;
    }

    
    public void setNamaKostum(String namaKostum) {
        this.namaKostum = namaKostum;
    }

    public void setHari(int hari) {
        this.hari = hari;
    }

    public double hitungBiaya() {
        return hargaPerHari * hari;
    }
}
