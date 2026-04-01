// Node khusus untuk Tree
class NodeTree {
    String genre;
    NodeTree left, right;

    public NodeTree(String genre) {
        this.genre = genre;
        this.left = this.right = null;
    }
}

public class Genre {
    NodeTree root;

    // FITUR: Tambah Genre Baru ke dalam Tree
    public void tambahGenre(String genre) {
        root = insertRecursive(root, genre);
    }

    private NodeTree insertRecursive(NodeTree current, String genre) {
        if (current == null) {
            return new NodeTree(genre);
        }

        // Jika alfabet genre baru lebih kecil, ke kiri. Jika besar, ke kanan.
        if (genre.compareToIgnoreCase(current.genre) < 0) {
            current.left = insertRecursive(current.left, genre);
        } else if (genre.compareToIgnoreCase(current.genre) > 0) {
            current.right = insertRecursive(current.right, genre);
        }

        return current;
    }

    // FITUR: Tampilkan Genre secara Berurutan (In-order Traversal)
    public void tampilkanKategori() {
        System.out.println("\n=== DAFTAR KATEGORI (TREE) ===");
        printInOrder(root);
    }

    private void printInOrder(NodeTree node) {
        if (node != null) {
            printInOrder(node.left); // Cek kiri
            System.out.println("- " + node.genre); // Cetak diri sendiri
            printInOrder(node.right); // Cek kanan
        }
    }
}