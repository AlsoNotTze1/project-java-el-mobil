public class Mobil {
    // Atribut
    String merk;
    String model;
    int tahunPembuatan;

    // Konstruktor
    public Mobil(String merk, String model, int tahunPembuatan) {
        this.merk = merk;
        this.model = model;
        this.tahunPembuatan = tahunPembuatan;
    }

    // Method untuk menampilkan informasi mobil
    public void tampilkanInfo() {
        System.out.println("Merk           : " + merk);
        System.out.println("Model          : " + model);
        System.out.println("Tahun Pembuatan: " + tahunPembuatan);
        System.out.println("---------------------------");
    }

    // Method main untuk menjalankan program
    public static void main(String[] args) {
        // Membuat dua objek Mobil dengan nilai berbeda
        Mobil mobil1 = new Mobil("Toyota", "Avanza", 2020);
        Mobil mobil2 = new Mobil("Honda", "Civic", 2022);

        // Menampilkan informasi masing-masing mobil
        System.out.println("Informasi Mobil 1:");
        mobil1.tampilkanInfo();

        System.out.println("Informasi Mobil 2:");
        mobil2.tampilkanInfo();
    }
}
