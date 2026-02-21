public class MataKuliahMain18 {
    public static void main(String[] args) {
        MataKuliah18 mk1 = new MataKuliah18();
        mk1.kode = "MK001";
        mk1.nama = "Pemrograman Berorientasi Objek";
        mk1.sks = 3;
        mk1.tampilkanInfo();

        MataKuliah18 mk2 = new MataKuliah18("MK002", "Basis Data", 3);
        mk2.tampilkanInfo();

        MataKuliah18 mk3 = new MataKuliah18("MK003", "Jaringan Komputer", 2);
        mk3.tampilkanInfo();
    }
}
