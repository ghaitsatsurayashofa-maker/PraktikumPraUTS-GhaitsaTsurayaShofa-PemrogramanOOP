package F1_Praktik5;

public class Mahasiswa {
    // Atribut private (Enkapsulasi)
    private String nama;
    private int sks;

    // Constructor
    public Mahasiswa(String nama, int sks) {
        this.nama = nama;
        this.sks = sks;
    }

    
    public void setSks(int sks) {
        this.sks = sks;
    }

    
    public int getSks() {
        return sks;
    }

    
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("SKS: " + sks);
    }
}
