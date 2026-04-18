package E1.E1_Praktik2;

public class Motor2Beraksi {
    public static void main(String[] args) {
        // Membuat objek awal (Hitam, Yamaha)
        Motor2 motor = new Motor2("Hitam", "Yamaha");
        motor.tampilkanInfo();

        
        motor.setWarna("Biru");
        motor.setMerk("Suzuki");
        
        
        motor.tampilkanInfo();
    }
}