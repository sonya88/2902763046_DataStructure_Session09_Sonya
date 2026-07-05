package FORUM_SESSION9;

public class LinkedList {
    Node head;

    // Struktur Node
    static class Node {
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }

    // 1. Menghapus Node Pertama
    public void removeFirst() {
        if (head == null) {
            System.out.println("List kosong, tidak ada yang bisa dihapus.");
            return;
        }
        head = head.next; // Pindahkan head ke node kedua
    }

    // 2. Menghapus Node di Posisi Tertentu (0-indexed)
    public void removeAt(int position) {
        if (head == null) return;

        // Jika yang dihapus adalah posisi target pertama (index 0)
        if (position == 0) {
            head = head.next;
            return;
        }

        Node prev = head;
        // Cari node tepat sebelum posisi yang ingin dihapus
        for (int i = 0; prev != null && i < position - 1; i++) {
            prev = prev.next;
        }

        // Jika posisi melebihi panjang linked list
        if (prev == null || prev.next == null) {
            System.out.println("Posisi tidak ditemukan.");
            return;
        }

        // Node prev.next adalah node yang akan dihapus
        Node nextNode = prev.next.next;
        prev.next = nextNode; // Hubungkan prev langsung ke nextNode
    }

    // 3. Menghapus Node Terakhir
    public void removeLast() {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }
        
        // Jika hanya ada satu node
        if (head.next == null) {
            head = null;
            return;
        }

        // Cari node kedua terakhir
        Node prev = head;
        while (prev.next.next != null) {
            prev = prev.next;
        }

        // Putus hubungan dengan node terakhir
        prev.next = null;
    }

    // Helper untuk mencetak Linked List
    public void printList() {
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    // Helper untuk menambah data di awal (untuk testing)
    public void push(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }
}