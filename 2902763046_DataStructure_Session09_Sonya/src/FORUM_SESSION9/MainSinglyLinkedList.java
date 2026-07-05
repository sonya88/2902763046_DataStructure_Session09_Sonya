package FORUM_SESSION9;
public class MainSinglyLinkedList {
	    public static void main(String[] args) {
	        SinglyLinkedList list = new SinglyLinkedList();

	        System.out.println("--- Simulasi Insertion ---");

	        // 1. Menguji Insert di Akhir (Tail)
	        list.insertAtTail(20);
	        list.insertAtTail(30);
	        System.out.print("Setelah insertAtTail(20) dan (30): ");
	        list.printList();

	        // 2. Menguji Insert di Awal (Head)
	        list.insertAtHead(10);
	        System.out.print("Setelah insertAtHead(10): ");
	        list.printList();

	        // 3. Menguji Insert di Akhir lagi
	        list.insertAtTail(50);
	        System.out.print("Setelah insertAtTail(50): ");
	        list.printList();

	        // 4. Menguji Insert di Tengah (Posisi indeks 3, di antara 30 dan 50)
	        // Keadaan list saat ini: [0]:10 -> [1]:20 -> [2]:30 -> [3]:50
	        list.insertAtPosition(40, 3);
	        System.out.print("Setelah insertAtPosition(40, posisi 3): ");
	        list.printList();
	    }
	}