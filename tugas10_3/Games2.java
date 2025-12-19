package tugas10_3;

class Games2 extends Produk2 {
    int waktuMain;

    Games2(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    String getInfoProduk() {
        return "Game | " + super.getInfoProduk() +
               " | Waktu Main: " + waktuMain + " jam";
    }
}
