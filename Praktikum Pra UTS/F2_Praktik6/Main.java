package F2_Praktik6;

public class Main {
    public static void main(String[] args) {
        // Objek Mahasiswa
        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.nama = "Budi";
        mahasiswa.umur = 20;     
        mahasiswa.nim = "123456";
        mahasiswa.tampilkanInfo();
        mahasiswa.tampilkanNim();

        System.out.println("--------------------");

        // Objek Dosen
        Dosen dosen = new Dosen();
        dosen.nama = "Dr. Ahmad";
        dosen.umur = 40;
        dosen.nidn = "654321";
        dosen.tampilkanInfo();
        dosen.tampilkanNidn();
    }
}
