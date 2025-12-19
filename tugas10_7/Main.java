package tugas10_7;

public class Main {
    public static void main(String[] args) {

        Kendaraan k1 = new Mobil("Avanza", "Darat");
        Kendaraan k2 = new Pesawat("Boeing 737", "Udara");
        Kendaraan k3 = new KapalLaut("PELNI", "Laut");

        k1.informasi();
        k2.informasi();
        k3.informasi();
    }
}
