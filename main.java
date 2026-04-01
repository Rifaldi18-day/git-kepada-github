import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        // --- INISIALISASI OBJEK DARI CLASS LAIN ---
        manajemenbuku perpus = new manajemenbuku(); // Objek untuk mengelola Linked List buku
        Antrian loket = new Antrian();              // Objek untuk mengelola Queue (antrean)
        riwayatAktivitas log = new riwayatAktivitas(); // Objek untuk mencatat log (Stack)
        Genre kategori = new Genre();               // Objek untuk struktur Genre (Tree)
        PetaPerpus denah = new PetaPerpus();        // Objek untuk denah lokasi (Graph)
        
        // --- DEKLARASI VARIABEL UTAMA ---
        // databasePeminjam menggunakan ArrayList untuk menyimpan riwayat siapa pinjam apa
        ArrayList<String> databasePeminjam = new ArrayList<>(); 
        int pilihan, pilQueue, metode, pilSort;
        String keyword, kd, nama;
        Scanner input = new Scanner(System.in);

        // --- KONFIGURASI AWAL GRAPH (DENAH) ---
        denah.tambahLokasi("Pintu");
        denah.tambahLokasi("Rak Fiksi");
        denah.tambahJalan("Pintu", "Rak Fiksi", 3); // Jarak antar titik adalah 3 meter

        do {
            // TAMPILAN MENU UTAMA
            System.out.println("\n=== MENU LIBSMART SYSTEM ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Lihat Koleksi & Urutkan");
            System.out.println("3. Cari Buku (Kode/Judul/Genre)");
            System.out.println("4. Layanan Pinjam");
            System.out.println("5. Antrean Pengembalian & Denda");
            System.out.println("6. Struktur Genre & Denah");
            System.out.println("7. Riwayat Aktivitas");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu: ");
            pilihan = input.nextInt(); 
            input.nextLine(); // Membersihkan sisa enter agar tidak error saat input String

            switch (pilihan) {
                case 1: // FITUR: INSERT DATA KE LINKED LIST
                    System.out.print("Judul: "); String jdl = input.nextLine();
                    System.out.print("Kode: "); kd = input.nextLine();
                    System.out.print("Genre: "); String gr = input.nextLine();
                    System.out.print("Rak: "); String rk = input.nextLine();
                    perpus.tambahbuku(new daftarbuku(jdl, kd, gr, rk)); // Simpan ke Linked List
                    kategori.tambahGenre(gr); // Tambah ke struktur Tree
                    log.tambahRiwayat("Tambah buku: " + jdl); // Catat ke Stack riwayat
                    break;

                case 2: // FITUR: VIEW & SORTING (BUBBLE SORT)
                    perpus.tampilkanSemuaBuku();
                    System.out.println("\n1. Urut Judul | 2. Urut Kode | 0. Tidak");
                    pilSort = input.nextInt();
                    if (pilSort != 0) perpus.urutkanBuku(pilSort);
                    break;

                case 3: // FITUR: SEARCHING
    System.out.println("\n--- PENCARIAN BUKU ---");
    System.out.println("1. Binary Search (Kode)");
    System.out.println("2. Linear Search (Judul/Genre)");
    metode = input.nextInt(); input.nextLine(); 
    System.out.print("Masukkan kata kunci: ");
    keyword = input.nextLine();
    
    // Proses pencarian
    daftarbuku hasil = (metode == 1) ? perpus.binarySearchByKode(keyword) : perpus.cariFleksibel(keyword);
    
    if (hasil != null) {
        // PERBAIKAN DI SINI: Pastikan memanggil hasil.rak, bukan hasil.genre
        System.out.println("\n[ DATA DITEMUKAN ]");
        System.out.println("Judul : " + hasil.judul);
        System.out.println("Kode  : " + hasil.kode);
        System.out.println("Genre : " + hasil.genre);
        System.out.println("Lokasi: " + hasil.rak); // Ini yang nampilin nama Rak-nya
    } else {
        System.out.println("Maaf, buku tidak ditemukan.");
    }
    break;

                case 4: // FITUR: ARRAYLIST (DATABASE PEMINJAM)
                    System.out.println("\n1. Pinjam & Catat | 2. Lihat Database");
                    pilQueue = input.nextInt(); input.nextLine();
                    if (pilQueue == 1) {
                        System.out.print("Nama Peminjam: "); nama = input.nextLine();
                        System.out.print("Kode Buku: "); kd = input.nextLine();
                        daftarbuku b = perpus.getBukuByKode(kd); // Cek apakah bukunya ada
                        if (b != null) {
                            databasePeminjam.add("Nama: " + nama + " | Buku: " + b.judul); // Masuk ArrayList
                            loket.masukAntrian(nama, b, 1); // Masuk Queue (antrean fisik)
                            System.out.println("Data tersimpan di Database!");
                        } else { System.out.println("Maaf, Kode Buku tidak terdaftar!"); }
                    } else {
                        System.out.println("--- ISI DATABASE PEMINJAM ---");
                        for (String s : databasePeminjam) System.out.println(s);
                    }
                    break;

                case 5: // FITUR: QUEUE (PENGEMBALIAN)
                    System.out.print("Input jumlah hari pinjam: ");
                    int hari = input.nextInt();
                    loket.layaniPengembalian(hari); // Memproses antrean paling depan & hitung denda
                    break;

                case 6: // FITUR: TREE & GRAPH
                    System.out.println("\n--- HIERARKI GENRE ---");
                    kategori.tampilkanKategori();
                    System.out.println("\n--- JARAK ANTAR RAK ---");
                    denah.cetakDenah();
                    break;

                case 7: // FITUR: STACK (LOG)
                    log.tampilkanSemuaRiwayat(); // Menampilkan riwayat dari yang terbaru
                    break;
            }
        } while (pilihan != 0); // Program berhenti jika input 0
    }
}