package tugas10_1;

class BujurSangkar extends Bentuk {
    double sisi;

    BujurSangkar(double s) {
        sisi = s;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}