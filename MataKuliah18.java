public class MataKuliah18 {
    String kode;
    String nama;
    int sks;

    MataKuliah18() {
    }

    MataKuliah18(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    void tampilkanInfo() {
        System.out.println("Kode: " + kode);
        System.out.println("Nama: " + nama);
        System.out.println("SKS: " + sks);
    }
    
    void ubahSks(int sksBaru) {
        if (sksBaru < 0) {
            System.out.println("Sks harus lebih besar dari 0!");
        } else {
            sks = sksBaru;
        }
    }

    void tambahJam(int jamBaru) {
        if (jamBaru < 0) {
            System.out.println("Jam tidak valid!");
        } else {
            sks += jamBaru;
        }
    }

    void kurangJam(int jamBaru) {
        if (jamBaru < 0) {
            System.out.println("Jam tidak valid!");
        } else {
            sks -= jamBaru;
        }
    }

    
}
