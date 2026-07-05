

import java.io.BufferedReader; // Mengimpor kelas untuk membaca teks dari file secara efisien
import java.io.FileReader; // Mengimpor kelas pembaca stream karakter dari file fisik
import java.io.FileWriter; // Mengimpor kelas penulis stream karakter langsung ke file fisik
import java.io.IOException; // Mengimpor penanganan exception khusus error Input/Output file
import java.util.ArrayList; // Mengimpor struktur data list dinamis ArrayList
import java.util.List; // Mengimpor interface standar koleksi data List

public class DataFileIo { // Deklarasi kelas utilitas untuk manajemen File I/O Anggota

    
    public static void simpanAnggota(List<Anggota> daftarAnggota, String namaFile) { // Menerima list data dan nama file target
        try (FileWriter writer = new FileWriter(namaFile)) { // Membuka file writer langsung menggunakan try-with-resources
            for (Anggota a : daftarAnggota) { // Melakukan perulangan untuk menyisir setiap objek Anggota di dalam list
                writer.write(a.getId() + ";" + a.getNama() + ";" + a.getKodeUnik() + "\n"); // Proses tulis teks
            } 

            System.out.println("Data berhasil disimpan ke " + namaFile); // Menampilkan pesan sukses ke Terminal
        } catch (IOException e) { // Menangkap error apabila file gagal ditulis/dibuat
            System.out.println("Gagal menyimpan file: " + e.getMessage()); // Menampilkan rincian pesan error ke layar
        } // Penutup blok try-catch
    }
    // Method untuk membaca file teks dan mengembalikannya ke dalam bentuk List<Anggota>
    public static List<Anggota> bacaAnggota(String namaFile) { // Menerima parameter nama file yang akan dibongkar
        List<Anggota> daftarAnggota = new ArrayList<>(); // Menyiapkan wadah ArrayList kosong untuk menampung objek

        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) { // Membuka BufferedReader dan FileReader secara aman
            String baris; // Menyediakan variabel String sementara untuk membaca baris demi baris teks
            while ((baris = reader.readLine()) != null) { // Looping membaca baris teks dari atas sampai file habis (null)
                if (baris.isBlank()) continue; // Validasi sesuai contoh kamu: abaikan dan lewati jika ada baris kosong
                String[] bagian = baris.split(";"); // Memotong kalimat teks berdasarkan karakter titik koma (;) menjadi array
                String id = bagian[0]; // Pecahan indeks ke-0 disimpan ke variabel lokal id
                String nama = bagian[1]; // Pecahan indeks ke-1 disimpan ke variabel lokal nama
                String getKodeUnik = bagian[2]; // Pecahan indeks ke-2 disimpan ke variabel lokal getKodeUnik
                daftarAnggota.add(new Anggota(id, nama, getKodeUnik)); // Merakit objek Anggota baru dan memasukkannya ke dalam list
            } // Penutup blok perulangan while
        } catch (IOException e) { // Menangkap error apabila file tidak ditemukan atau rusak saat dibaca
            System.out.println("Gagal membaca file: " + e.getMessage()); // Menampilkan informasi error ke layar console
        }

        return daftarAnggota;
    }
} 