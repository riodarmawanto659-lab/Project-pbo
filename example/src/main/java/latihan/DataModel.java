package latihan;

public class DataModel {
    private int id;
    private String nama;
    private int jumlah;
    private double totalHarga;
    private String namaBarang;

    public DataModel(int id, String nama, int jumlah, double totalHarga, String namaBarang) {
        this.id = id;
        this.nama = nama;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
        this.namaBarang = namaBarang;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public int getJumlah() { return jumlah; }
    public double getTotalHarga() { return totalHarga; }
    public String getNamaBarang() { return namaBarang; }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setId(int id) {
        this.id = id;
    }
}
