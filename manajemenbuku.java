import java.util.ArrayList;
import java.util.List;

// Class Node untuk struktur Linked List
class Node {
    daftarbuku data; // Menyimpan objek buku
    Node next;       // Penunjuk ke gerbong/buku selanjutnya

    public Node(daftarbuku data) {
        this.data = data;
        this.next = null;
    }
}

public class manajemenbuku {
    Node head; // Titik awal Linked List

    // Menambah buku ke urutan paling akhir (Linked List)
    public void tambahbuku(daftarbuku bukubaru) {
        Node newNode = new Node(bukubaru);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Sistem: buku '" + bukubaru.judul + "' berhasil disimpan.");
    }

    // Fitur Sorting: Bubble Sort untuk mengurutkan data
    // Penting: Binary Search hanya bisa jalan kalau data sudah urut
    public void urutkanBuku(int berdasarkan) {
        if (head == null || head.next == null) return;
        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {
                // Berdasarkan 1 = Judul, Berdasarkan 2 = Kode
                boolean harusTukar = (berdasarkan == 1) 
                    ? current.data.judul.compareToIgnoreCase(current.next.data.judul) > 0
                    : current.data.kode.compareToIgnoreCase(current.next.data.kode) > 0;
                
                if (harusTukar) {
                    daftarbuku temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    // ALGORITMA BINARY SEARCH (Mencari berdasarkan Kode)
    public daftarbuku binarySearchByKode(String target) {
        urutkanBuku(2); // Urutkan kode dulu (Syarat Binary Search)
        List<daftarbuku> list = new ArrayList<>();
        Node temp = head;
        // Pindahkan Linked List ke ArrayList agar bisa akses indeks tengah
        while (temp != null) { 
            list.add(temp.data); 
            temp = temp.next; 
        }

        int l = 0, r = list.size() - 1;
        while (l <= r) {
            int m = l + (r - l) / 2; // Cari titik tengah
            int res = target.compareToIgnoreCase(list.get(m).kode);
            if (res == 0) return list.get(m); // Ketemu!
            if (res > 0) l = m + 1; // Cari di kanan
            else r = m - 1;         // Cari di kiri
        }
        return null;
    }

    // ALGORITMA LINEAR SEARCH (Cari Fleksibel: Judul atau Genre)
    public daftarbuku cariFleksibel(String keyword) {
        Node temp = head;
        while (temp != null) {
            // Cek satu per satu apakah keyword ada di Judul, Genre, atau Kode
            if (temp.data.judul.toLowerCase().contains(keyword.toLowerCase()) || 
                temp.data.genre.equalsIgnoreCase(keyword) ||
                temp.data.kode.equalsIgnoreCase(keyword)) {
                return temp.data; // Ketemu!
            }
            temp = temp.next; // Geser ke buku berikutnya
        }
        return null;
    }

    // Ambil buku berdasarkan kode (tanpa pesan sistem tambahan)
    public daftarbuku getBukuByKode(String kode) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.kode.equalsIgnoreCase(kode)) return temp.data;
            temp = temp.next;
        } 
        return null;
    }

    public void tampilkanSemuaBuku() {
        if (head == null) { System.out.println("Koleksi kosong."); return; }
        Node temp = head;
        System.out.println("\n--- DAFTAR KOLEKSI BUKU ---");
        while (temp != null) {
            System.out.println("Kode: " + temp.data.kode + " | Judul: " + temp.data.judul + " | Genre: " + temp.data.genre);
            temp = temp.next;
        }
    }
    
}