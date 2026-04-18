package F3_Praktik7;

// Class Induk
class Hewan {
    void suara() {
        System.out.println("Suara hewan");
    }
}

// Subclass dari Hewan
class Herbivora extends Hewan {
    void suara() {
        System.out.println("Suara herbivora");
    }
}

// Subclass dari Hewan
class Karnivora extends Hewan {
    void suara() {
        System.out.println("Suara karnivora");
    }
}

// Subclass dari Herbivora (Cucu dari Hewan)
class Kelinci extends Herbivora {
    void suara() {
        System.out.println("Suara kelinci");
    }
}