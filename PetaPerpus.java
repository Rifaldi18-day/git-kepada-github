import java.util.LinkedList;

class Lokasi {
    String nama;
    // Penampung jalan ke lokasi lain (Adjacent List)
    LinkedList<Jalur> rute;

    public Lokasi(String nama) {
        this.nama = nama;
        this.rute = new LinkedList<>();
    }
}

class Jalur {
    Lokasi tujuan;
    int jarak;

    public Jalur(Lokasi tujuan, int jarak) {
        this.tujuan = tujuan;
        this.jarak = jarak;
    }
}

public class PetaPerpus {
    LinkedList<Lokasi> daftarLokasi = new LinkedList<>();

    // Menambah titik lokasi (misal: "Rak Fiksi")
    public void tambahLokasi(String nama) {
        daftarLokasi.add(new Lokasi(nama));
    }

    // Menyambungkan dua lokasi (misal: Pintu ke Rak A sejauh 5 meter)
    public void tambahJalan(String asal, String tujuan, int jarak) {
        Lokasi lokAsal = cariLokasi(asal);
        Lokasi lokTujuan = cariLokasi(tujuan);

        if (lokAsal != null && lokTujuan != null) {
            lokAsal.rute.add(new Jalur(lokTujuan, jarak));
            lokTujuan.rute.add(new Jalur(lokAsal, jarak)); // Bolak-balik
        }
    }

    private Lokasi cariLokasi(String nama) {
        for (Lokasi l : daftarLokasi) {
            if (l.nama.equalsIgnoreCase(nama)) return l;
        }
        return null;
    }

    public void cetakDenah() {
        System.out.println("\n=== DENAH LOKASI PERPUSTAKAAN (GRAPH) ===");
        for (Lokasi l : daftarLokasi) {
            System.out.print(l.nama + " terhubung ke: ");
            for (Jalur j : l.rute) {
                System.out.print(j.tujuan.nama + " (" + j.jarak + "m) ");
            }
            System.out.println();
        }
    }
}