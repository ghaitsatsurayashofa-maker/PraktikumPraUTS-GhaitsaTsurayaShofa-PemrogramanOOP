package E2_Praktik3;

public class SepedaBeraksi {
    public static void main(String[] args) {
        // Membuat objek sepeda (Polygon, 20 km/jam)
        Sepeda sepeda = new Sepeda("Polygon", 20);
        sepeda.tampilkanInfo();

        // Mengubah kecepatan menggunakan parameter (30)
        sepeda.ubahKecepatan(30);
        
        
        sepeda.tampilkanInfo();
    }
}
