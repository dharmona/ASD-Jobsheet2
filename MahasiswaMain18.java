public class MahasiswaMain18 {
    public static void main(String[] args) {
        Mahasiswa18 mhs1 = new Mahasiswa18();
        mhs1.nama = "Pandhu Arya";
        mhs1.nim = "241075192873";
        mhs1.kelas = "RPL 1";
        mhs1.ipk = 3.8;

        mhs1.tampilkanInfo();
        mhs1.ubahKelas("SIB 1F");
        mhs1.ubahIpk(3.9);
        mhs1.tampilkanInfo();

        Mahasiswa18 mhs2 = new Mahasiswa18("241075192874", "Asfina", "RPL 1", 3.2);
        mhs2.ubahIpk(3.8);
        mhs2.tampilkanInfo();

        Mahasiswa18 mhs3 = new Mahasiswa18("241075192875", "Andini", "RPL 1", 2.5);
        mhs3.tampilkanInfo();
    }
}
