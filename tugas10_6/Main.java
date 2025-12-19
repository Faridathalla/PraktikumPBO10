package tugas10_6;

public class Main {
    public static void main(String[] args) {

        Produk2 p1 = new Komik2(400, "Naruto", "Masashi Kishimoto");
        Produk2 p2 = new Games2(7, "GTA V", "Rockstar");

        System.out.println(p1.getInfoProduk());
        System.out.println(p2.getInfoProduk());
    }
}
