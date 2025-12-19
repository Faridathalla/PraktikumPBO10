package tugas10_1;

class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    PersegiPanjang(double p, double l) {
        panjang = p;
        lebar = l;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}
