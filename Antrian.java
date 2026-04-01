class NodeAntrean {
    String namaPengunjung;     // Nama orang yang antre
    daftarbuku bukuDipinjam;   // Objek buku yang mau dikembalikan
    int hariPinjam;            // Simulasi hari ke-berapa dia mulai pinjam
    NodeAntrean next;          // Menunjuk ke orang di belakangnya

    public NodeAntrean(String nama, daftarbuku buku, int hari) {
        this.namaPengunjung = nama;
        this.bukuDipinjam = buku;
        this.hariPinjam = hari;
        this.next = null; // Awalnya tidak menunjuk siapa pun
    }
}

public class Antrian {
    NodeAntrean front; // Orang paling depan (dekat loket)
    NodeAntrean rear;  // Orang paling belakang (baru datang)

    //fitur antri
    public void masukAntrian(String nama, daftarbuku buku, int hari) {
        NodeAntrean newNode = new NodeAntrean(nama, buku, hari);

        if (rear == null) { //jika loket kosong
            front = rear = newNode; //dia jadi yang pertama dan terakhir
        } 
        //jika sudah ada orang, orang terakhir akan ada di belakang yang tadi
        rear.next = newNode;
        rear = newNode;
        System.out.println("Sistem: " + nama + " masuk antrian. ");
    } 
    // FITUR: Melayani & Hitung Denda (Dequeue)
    public void layaniPengembalian(int hariSekarang) {
        if (front == null) { // Cek apakah ada orang di barisan
            System.out.println("Sistem: Tidak ada antrean.");
            return; 
        }
        // Ambil data orang paling depan (front)
        NodeAntrean diproses = front;
        // Geser 'front' ke orang di belakangnya (orang depan keluar barisan)
        front = front.next;

        // Jika setelah geser ternyata kosong, rear juga harus null
        if (front == null) rear = null;

        // LOGIKA DENDA RP 5.000
        int lamaPinjam = hariSekarang - diproses.hariPinjam;
        int denda = 0;
        
        // Cek apakah lama pinjam melebihi batas (misal batasnya 7 hari)
        if (lamaPinjam > diproses.bukuDipinjam.batasHari) {
            denda = (lamaPinjam - diproses.bukuDipinjam.batasHari) * 5000;
        }

        System.out.println("\n--- Melayani: " + diproses.namaPengunjung + " ---");
        System.out.println("Buku: " + diproses.bukuDipinjam.judul);
        if (denda > 0) {
            System.out.println("STATUS: TELAT! Denda: Rp " + denda);
        } else {
            System.out.println("STATUS: Tepat waktu. Bebas denda.");
        }
    }
}