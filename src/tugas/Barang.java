package tugas;

public class Barang {
    // Atribut: data yang dimiliki setiap barang
    private String nama;
    private double harga;
    private int stok;

    // Constructor: dipanggil saat objek dibuat
    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter: cara membaca atribut dari luar class
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Mengubah objek menjadi satu baris teks untuk disimpan ke berkas
    public String keBaris() {
        return nama + ";" + harga + ";" + stok;
    }

    // Mengembalikan keterangan barang dalam bentuk teks
    public String info() {
        return nama + " | Harga: Rp" + harga + " | Stok: " + stok;
    }
}