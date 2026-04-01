// Node untuk menyimpan setiap baris riwayat
class NodeStack {
    String aksi; // Keterangan aktivitas (misal: "Tambah Buku")
    NodeStack next; // Menunjuk ke aktivitas di bawahnya

    public NodeStack(String aksi) {
        this.aksi = aksi;
        this.next = null;
    }
}
public class riwayatAktivitas {
    NodeStack top; // Bagian atas tumpukan
    
    // FITUR: Catat Aktivitas Baru (Push)
    public void tambahRiwayat(String pesan) {
        NodeStack newNode = new NodeStack(pesan);
        if (top == null) {
            top = newNode;
        } else {
            // Aktivitas baru diletakkan di atas (menindih yang lama)
            newNode.next = top;
            top = newNode;
        }
        System.out.println("Log: Aktivitas tercatat ke sistem.");
    }
    // FITUR: Lihat Riwayat Terakhir & Hapus (Pop / Undo)
    public void hapusRiwayatTerakhir() {
        if (top == null) {
            System.out.println("Riwayat kosong.");
            return;
        }
        System.out.println("Menghapus riwayat terakhir: " + top.aksi);
        top = top.next; // Top berpindah ke aktivitas sebelumnya
    }
    // FITUR: Tampilkan Semua Riwayat (Dari yang terbaru ke terlama)
    public void tampilkanSemuaRiwayat() {
        if (top == null) {
            System.out.println("Belum ada aktivitas.");
            return;
        }
        System.out.println("\n=== RIWAYAT AKTIVITAS ===");
        NodeStack temp = top;
        while (temp != null) {
            System.out.println("- " + temp.aksi);
            temp = temp.next;
        }
    }
}
