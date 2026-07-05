
import java.util.ArrayList;
import java.util.List; // Mengimpor interface List sebagai tipe data kontainer koleksi

public class Main { 
    public static void main(String[] args) { 
        String namaFile = "Data_Kampus.txt";
        // ================= UJI 1: SIMPAN 3 ANGGOTA =================
        System.out.println("=== TAHAP 1: MEMBUAT DATA DAN SIMPAN KE FILE ===");

        List<Anggota> daftarBaru = new ArrayList<>(); // Membuat kontainer list sementara untuk diisi data uji coba
        daftarBaru.add(new Anggota("111", "Lala move", "M")); // Membuat data Anggota tipe Mahasiswa (M)
        daftarBaru.add(new Anggota("222", "Pak Rawrr", "D")); // Membuat data Anggota tipe Dosen (D)
        daftarBaru.add(new Anggota("333", "Pak Baha", "K")); // Membuat data Anggota tipe Karyawan (K)

        DataFileIo.simpanAnggota(daftarBaru, namaFile); // Memanggil fungsi simpanAnggota milik kelas utilitas AnggotaFileIO

        // ================= UJI 2: BACA ULANG FILE =================
        System.out.println();
        List<Anggota> dataDimuat = DataFileIo.bacaAnggota(namaFile); // Membaca file txt dan memindahkan hasilnya ke list baru

        // ================= UJI 3: TAMPILKAN HASILNYA =================
        System.out.println();
        for (Anggota a : dataDimuat) { // Lakukan perulangan untuk menyisir objek dari list data dari atas ke bawah
            a.tampilkanDetail(); // Memanggil fungsi tampilkanDetail() objek untuk memilah peran di terminal
        }
    } 
}