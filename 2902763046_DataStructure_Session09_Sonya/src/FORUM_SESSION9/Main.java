package FORUM_SESSION9;
public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // Membuat list: 50 -> 40 -> 30 -> 20 -> 10 -> NULL
        list.push(10);
        list.push(20);
        list.push(30);
        list.push(40);
        list.push(50);

        System.out.println("Linked List Awal:");
        list.printList();
        System.out.println("-------------------------------------");

        // 1. Test Uji Hapus Node Pertama
        list.removeFirst();
        System.out.println("Setelah removeFirst() (Menghapus 50):");
        list.printList();

        // 2. Test Uji Hapus Node Terakhir
        list.removeLast();
        System.out.println("\nSetelah removeLast() (Menghapus 10):");
        list.printList();

        // 3. Test Uji Hapus Node di Tengah (Posisi indeks 1 dari list saat ini: 40 -> 30 -> 20)
        // Indeks 0 = 40, Indeks 1 = 30, Indeks 2 = 20
        list.removeAt(1);
        System.out.println("\nSetelah removeAt(1) (Menghapus 30):");
        list.printList();
    }
}