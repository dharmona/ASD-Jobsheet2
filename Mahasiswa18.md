# PERCOBAAN 1

1.	Sebutkan dua karakteristik class atau object!

Dua karakteristik utama class/object dalam OOP adalah:
Atribut (Property / State) => Data atau variabel yang dimiliki oleh object.
Method (Behavior / Perilaku) => Fungsi atau tindakan yang dapat dilakukan oleh object.

2.	Perhatikan class Mahasiswa pada Praktikum 1 tersebut, ada berapa atribut yang dimiliki oleh class Mahasiswa? Sebutkan apa saja atributnya!

Terdapat 4 atribut, yaitu:
String nim;
String nama;
String kelas;
double ipk;

3.	Ada berapa method yang dimiliki oleh class tersebut? Sebutkan apa saja methodnya!

Terdapat 4 method, yaitu:
void tampilkanInfo()
void ubahKelas(String kelasBaru)
void ubahIpk(double ipkBaru)
String nilaiKinerja()

4.	Perhatikan method ubahIpk() yang terdapat di dalam class Mahasiswa. Modifikasi isi method tersebut sehingga IPK yang dimasukkan valid yaitu terlebih dahulu dilakukan pengecekan apakah IPK yang dimasukkan di dalam rentang 0.0 sampai dengan 4.0 (0.0 <= IPK <= 4.0). Jika IPK tidak pada rentang tersebut maka dikeluarkan pesan: "IPK tidak valid. Harus antara 0.0 dan 4.0".

```java
void ubahIpk(double ipkBaru) {
    if (ipkBaru >= 0.0 && ipkBaru <= 4.0) {
        ipk = ipkBaru;
    } else {
        System.out.println("IPK tidak valid. Harus antara 0.0 dan 4.0");
    }
}
```

5.	Jelaskan bagaimana cara kerja method nilaiKinerja() dalam mengevaluasi kinerja mahasiswa,  kriteria apa saja yang digunakan untuk menentukan nilai kinerja tersebut, dan apa yang dikembalikan (di-return-kan) oleh method nilaiKinerja() tersebut?

Method nilaiKinerja() berfungsi untuk mengevaluasi kinerja mahasiswa berdasarkan nilai IPK. Menggunakan struktur if-else if-else. Mengecek nilai IPK dari yang tertinggi ke terendah. Method ini mengembalikan String berupa kategori kinerja mahasiswa sesuai dengan IPK-nya.

6.	Commit dan push kode program ke Github

# PERCOBAAN 3
1.	Pada class Mahasiswa di Percobaan 3, tunjukkan baris kode program yang digunakan untuk mendeklarasikan konstruktor berparameter!

Yang memiliki isi, yaitu `Mahasiswa18 mhs2 = new Mahasiswa18("241075192874", "Asfina", "RPL 1", 3.2);`

2.	Perhatikan class MahasiswaMain. Apa sebenarnya yang dilakukan pada baris program berikut?  

Mengisi nilai konstruktor, supaya object langsung memiliki value

3.	Hapus konstruktor default pada class Mahasiswa, kemudian compile dan run program. Bagaimana hasilnya? Jelaskan mengapa hasilnya demikian!

Maka akan terjadi error karena contructor jadi bersifat wajib

4.	Setelah melakukan instansiasi object, apakah method di dalam class Mahasiswa harus diakses secara berurutan? Jelaskan alasannya!

Tidak, kita bebas memanggil yang diperlukan terlebih dahulu atau sesuai keinginan kita

5.	Buat object baru dengan nama mhs<NamaMahasiswa> menggunakan konstruktor berparameter dari class Mahasiswa!

```java
        Mahasiswa18 mhsAndini = new Mahasiswa18("241075192875", "Andini", "RPL 1", 2.5);
        mhsAndini.tampilkanInfo();
```

6.	Commit dan push kode program ke Github
