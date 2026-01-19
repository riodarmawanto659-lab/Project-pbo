package latihan;

public class CostumePremium extends Costume {

    public double biayaTambahan;

    public CostumePremium(String namaKostum, double hargaPerHari, double biayaTambahan) {
        super(namaKostum, hargaPerHari);
        this.biayaTambahan = biayaTambahan;
    }

    @Override
    public double hitungBiaya() {
        return getHargaPerHari() * getHari() + biayaTambahan;
    }
}
