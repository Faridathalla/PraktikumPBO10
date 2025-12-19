package tugas10_5;

class Produk2 {
    protected String judul;
    protected String penulis;

    Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    String getInfoProduk() {
        return "Judul: " + judul + " | Penulis: " + penulis;
    }
}

