package tugas10_4;

class Produk2 {
    protected String judul;
    protected String penulis;

    Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    String getInfoProduk() {
        return "Judul: " + judul + " | Penulis: " + penulis;
    }
}
