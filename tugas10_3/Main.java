package tugas10_3;

public class Main {
    public static void main(String[] args) {
        Produk2 k = new Komik2(400, "Naruto", "Masashi Kishimoto");
        Produk2 g = new Games2(7, "GTA V", "Rockstar");

        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}
