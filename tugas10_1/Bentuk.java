package tugas10_1;

public abstract class Bentuk {
    abstract double luas();

    public static void main(String[] args) {
        Bentuk b = new PersegiPanjang(10, 5);
        System.out.println("Luas: " + b.luas());
    }
}
