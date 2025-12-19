package tugas10_7;

class Mobil extends Kendaraan {

    Mobil(String nama, String jenis) {
        super(nama, jenis);
    }

    @Override
    void informasi() {
        System.out.println("Mobil");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}

