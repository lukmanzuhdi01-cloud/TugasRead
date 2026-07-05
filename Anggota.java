
public class Anggota { 
    private String id; // Atribut privat untuk menyimpan nomor identitas unik anggota
    private String nama; // Atribut privat untuk menyimpan nama lengkap anggota
    private String kodeUnik; // Atribut privat untuk menyimpan kode peran (M / D / K)

  
    public Anggota(String id, String nama, String kodeUnik) { // Menerima 3 parameter sekaligus
        this.id = id; 
        this.nama = nama;
        this.kodeUnik = kodeUnik;
    }
  
    // Method untuk mengakses atribut private Getter
    public String getNama(){return nama;}
    public String getId(){return id;}
    public String getKodeUnik(){return kodeUnik;}


    // Method untuk merangkai data menjadi format teks sebelum ditulis ke file txt
    public String formatSimpan() { // Mengembalikan string tunggal
        return id + "," + nama + "," + kodeUnik; // Menggabungkan data dengan pemisah koma
    } 

    // Method tunggal untuk menampilkan detail anggota berdasarkan kodenya
    public void tampilkanDetail() { // Fungsi untuk mencetak info
        String peran = "";
        
        // Memeriksa nilai kodeJenis untuk menentukan nama peran visualnya
        if (kodeUnik.equalsIgnoreCase("M")) { // Jika kodenya adalah M (Mahasiswa)
            peran = "Mahasiswa"; // Isi variabel peran dengan teks Mahasiswa
        } else if (kodeUnik.equalsIgnoreCase("D")) { // Jika kodenya adalah D (Dosen)
            peran = "Dosen"; // Isi variabel peran dengan teks Dosen
        } else if (kodeUnik.equalsIgnoreCase("K")) { // Jika kodenya adalah K (Karyawan)
            peran = "Karyawan"; // Isi variabel peran dengan teks Karyawan
        } else {// Kondisi ketika kode tidak merupakan salah satu diantara kode diatas
            peran = "Tidak Diketahui";
        }
        
        System.out.println("[Tipe: " + kodeUnik.toUpperCase() + "] " + peran + " -> ID: " + id + " | Nama: " + nama); // Cetak hasil akhir ke layar
    }
}