public class DosenMain18 {
    public static void main(String[] args) {
        Dosen18 d1 = new Dosen18();
        d1.nip = "D001";
        d1.nama = "Dr. John Doe";
        d1.statusAktif = true;
        d1.tahunBergabung = 2015;
        d1.bidangKeahlian = "Pemrograman";
        d1.tampilkanInfo();

        Dosen18 d2 = new Dosen18("D002", "Dr. Jane Smith", false, 2018, "Jaringan");
        d2.tampilkanInfo();

        Dosen18 d3 = new Dosen18("D003", "Dr. Emily Johnson", true, 2020, "Basis Data");
        d3.tampilkanInfo();
    }
}
