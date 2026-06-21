// Nama : Ahmad Haidar Ali
// NPM : 2410010303
package tugas;

public class MainBeraksi {
    public static void main(String[] args) {

        // 1. Array kategori (ukuran tetap, minimal 3)
        String[] kategori = {"Elektronik", "Makanan", "Minuman"};
        System.out.println("== Kategori Barang ==");
        for (String k : kategori) {
            System.out.println("- " + k);
        }

        System.out.println();

        // Membuat objek gudang dan menambah minimal 5 barang
        Gudang gudang = new Gudang("barang.txt");
        gudang.tambahBarang(new Barang("Kipas Angin",    8500000.0, 10));
        gudang.tambahBarang(new Barang("Lampu Tidur 3D",      1500000.0, 25));
        gudang.tambahBarang(new Barang("Televisi",   3500000.0, 15));
        gudang.tambahBarang(new Barang("Keripik",   3500.0, 100));
        gudang.tambahBarang(new Barang("Ale-Ale",  1000.0, 200));

        gudang.tampilkanSemua();

        System.out.println();

        // 2. Menyimpan seluruh data barang ke berkas teks
        gudang.simpanKeBerkas();

        System.out.println();

        // 3. Objek gudang baru, muat dari berkas, tampilkan, dan total nilai
        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();

        System.out.println();

        gudangBaru.tampilkanSemua();

        System.out.println();

        System.out.printf("Total nilai persediaan: Rp%,.0f%n", gudangBaru.totalNilai());
    }
}
