package tugas10_3;

class Produk2 {
    String judul;
    String penulis;

    Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    String getInfoProduk() {
        return "Judul: " + judul + " | Penulis: " + penulis;
    }
}