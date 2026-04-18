package E2_Praktik3;

public class Sepeda {
    // Atribut
    private String merk;
    private int kecepatan;

    // Constructor dengan Parameter
    public Sepeda(String merk, int kecepatan) {
        this.merk = merk;
        this.kecepatan = kecepatan;
    }

    // Metode dengan Parameter untuk mengubah kecepatan
    public void ubahKecepatan(int kecepatanBaru) {
        this.kecepatan = kecepatanBaru;
    }


    public void tampilkanInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Kecepatan: " + kecepatan + " km/jam");
    }
}