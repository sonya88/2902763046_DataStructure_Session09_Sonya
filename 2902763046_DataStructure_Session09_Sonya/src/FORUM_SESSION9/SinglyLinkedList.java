package FORUM_SESSION9;

public class SinglyLinkedList {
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

    // 1. Inserting an Element at the Head (Insert First)
    public void insertAtHead(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head; // Hubungkan node baru ke head saat ini
        head = newNode;      // Jadikan node baru sebagai head
    }

    // 2. Inserting an Element at the Tail (Insert Last)
    public void insertAtTail(int newData) {
        Node newNode = new Node(newData);

        // Jika list masih kosong, node baru langsung menjadi head
        if (head == null) {
            head = newNode;
            return;
        }

        // Jalankan perulangan untuk mencari node terakhir
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }

        // Ubah next dari node terakhir ke node baru
        last.next = newNode;
    }

    // 3. Inserting an Element at a Specific Position (0-indexed)
    public void insertAtPosition(int newData, int position) {
        // Jika posisi yang diminta adalah posisi awal (index 0)
        if (position == 0) {
            insertAtHead(newData);
            return;
        }

        Node newNode = new Node(newData);
        Node prev = head;

        // Cari node tepat sebelum posisi yang diinginkan
        for (int i = 0; prev != null && i < position - 1; i++) {
            prev = prev.next;
        }

        // Jika posisi yang diminta melebihi panjang list saat ini
        if (prev == null) {
            System.out.println("Posisi di luar jangkauan (Out of bounds).");
            return;
        }

        // Sambungkan pointer
        newNode.next = prev.next; // Node baru menunjuk ke node setelah prev
        prev.next = newNode;      // Node prev sekarang menunjuk ke node baru
    }

    // Helper untuk menampilkan isi Linked List
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }
}