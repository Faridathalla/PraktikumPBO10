package tugas10_7;

abstract class Kendaraan {
    protected String nama;
    protected String jenis;

    Kendaraan(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    abstract void informasi();
}

