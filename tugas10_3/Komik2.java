package tugas10_3;

class Komik2 extends Produk2 {
    int jumlahHalaman;

    Komik2(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    String getInfoProduk() {
        return "Komik | " + super.getInfoProduk() +
               " | Jumlah Halaman: " + jumlahHalaman;
    }
}
