package tugas10_5;

public class Main {
    public static void main(String[] args) {
        Produk2 p = new Komik2(400, "Naruto", "Masashi Kishimoto");

        p.setJudul("Naruto Shippuden");
        p.setPenulis("M. Kishimoto");

        System.out.println(p.getJudul());
        System.out.println(p.getPenulis());

        System.out.println(p.getInfoProduk());
    }
}
