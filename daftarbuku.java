public class daftarbuku {
    String judul;
    String kode;
    String genre;
    String rak; // Untuk fitur Tree/Graph lokasi rak
    int batasHari = 7; // Batas waktu pinjam 7 hari

    // Constructor untuk membuat objek buku baru
    public daftarbuku(String judul, String kode, String genre, String rak) {
        this.judul = judul;
        this.kode = kode;
        this.genre = genre;
        this.rak = genre;
    }
    // Method untuk menampilkan info buku
    public void tampilkanbuku() {
      System.out.println("[" + kode + "] " + judul + " | Genre: " + genre + " | Lokasi: " + rak);
    }
    // Node untuk menampung objek Buku di dalam Linked List
}
