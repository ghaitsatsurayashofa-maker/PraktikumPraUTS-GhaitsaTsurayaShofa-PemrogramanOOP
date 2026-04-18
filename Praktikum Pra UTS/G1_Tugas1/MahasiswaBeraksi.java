package G1_Tugas1;

public class MahasiswaBeraksi {
    public static void main(String[] args) {
        // Objek 1
        Mahasiswa mahasiswa1 = new Mahasiswa();
        mahasiswa1.nama = "Ghaitsa Tsuraya Shofa"; 
        mahasiswa1.nim = "I.2510651"; 
        mahasiswa1.tampilkanNama();
        mahasiswa1.tampilkanNim();
        mahasiswa1.olahraga();

        System.out.println("--------------------");

        // Objek 2
        Mahasiswa mahasiswa2 = new Mahasiswa();
        mahasiswa2.nama = "Budi";
        mahasiswa2.nim = "654321";
        mahasiswa2.tampilkanNama();
        mahasiswa2.tampilkanNim();
        mahasiswa2.olahraga();

        System.out.println("--------------------");

        // Objek 3
        Mahasiswa mahasiswa3 = new Mahasiswa();
        mahasiswa3.nama = "citra";
        mahasiswa3.nim = "112233";
        mahasiswa3.tampilkanNama();
        mahasiswa3.tampilkanNim();
        mahasiswa3.olahraga();
    }
}