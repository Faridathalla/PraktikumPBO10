package tugas10_6;

class Komik2 extends Produk2 {
    protected int jumlahHalaman;

    Komik2(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }


    @Override
    String getInfoProduk() {
        return "Komik | Judul: " + judul +
               " | Penulis: " + penulis +
               " | Jumlah Halaman: " + jumlahHalaman;
    }
}
