package tugas10_6;

class Games2 extends Produk2 {
    protected int waktuMain;

    Games2(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    String getInfoProduk() {
        return "Game | Judul: " + judul +
               " | Developer: " + penulis +
               " | Waktu Main: " + waktuMain + " jam";
    }
}

