package tugas10_7;

class KapalLaut extends Kendaraan {

    KapalLaut(String nama, String jenis) {
        super(nama, jenis);
    }

    @Override
    void informasi() {
        System.out.println("Kapal Laut");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}

