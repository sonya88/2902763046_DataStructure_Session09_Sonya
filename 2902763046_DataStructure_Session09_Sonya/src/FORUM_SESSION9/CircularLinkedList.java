package FORUM_SESSION9;

public class CircularLinkedList {
    Node last;

    // Struktur Node
    static class Node {
        int data;
        Node next;
        Node(int d) {
            data = d;
        }
    }

    public CircularLinkedList() {
        this.last = null;
    }

    // 1. Menambahkan data ke list yang masih kosong
    public void addToEmpty(int data) {
        if (last != null) return;

        Node newNode = new Node(data);
        last = newNode;
        last.next = last; // Menunjuk ke dirinya sendiri karena baru ada 1 node
    }

    // 2. Menambahkan data di awal list (Insert First)
    public void addFirst(int data) {
        if (last == null) {
            addToEmpty(data);
            return;
        }

        Node newNode = new Node(data);
        newNode.next = last.next; // newNode menunjuk ke head lama
        last.next = newNode;      // last sekarang menunjuk ke newNode (head baru)
    }

    // 3. Menambahkan data di akhir list (Insert Last)
    public void addLast(int data) {
        if (last == null) {
            addToEmpty(data);
            return;
        }

        Node newNode = new Node(data);
        newNode.next = last.next; // newNode menunjuk ke head
        last.next = newNode;      // last lama menunjuk ke newNode
        last = newNode;           // jadikan newNode sebagai last baru
    }

    // 4. Melintasi dan mencetak isi list (Traversal)
    public void printList() {
        if (last == null) {
            System.out.println("List kosong.");
            return;
        }

        Node head = last.next;
        Node temp = head;

        // Menggunakan do-while karena kita harus mencetak node pertama 
        // sebelum memeriksa apakah kita sudah berputar kembali ke head.
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(kembali ke awal: " + head.data + ")");
    }
}