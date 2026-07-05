package FORUM_SESSION9;
public class MainCircularLinkedList {
	    public static void main(String[] args) {
	        CircularLinkedList cll = new CircularLinkedList();

	        // 1. Masukkan data pertama saat list kosong
	        cll.addToEmpty(20);
	        
	        // 2. Masukkan data di awal (akan berada sebelum 20)
	        cll.addFirst(10);
	        cll.addFirst(5);

	        // 3. Masukkan data di akhir (akan berada setelah 20)
	        cll.addLast(30);
	        cll.addLast(40);

	        // Tampilkan hasil
	        System.out.println("Isi Circular Linked List:");
	        cll.printList();
	    }
	}