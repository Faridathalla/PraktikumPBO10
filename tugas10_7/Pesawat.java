package tugas10_7;

class Pesawat extends Kendaraan {

    Pesawat(String nama, String jenis) {
        super(nama, jenis);
    }

    @Override
    void informasi() {
        System.out.println("Pesawat");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}

