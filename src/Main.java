

public class Main {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;

        }
    }

    static class SinglyLinkedList {
        Node head;

        // Insertion Method for Singly Linked List

        void insert(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                return;

            } else {
                Node current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
        }

        void printList() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + "--->");
                current = current.next;
            }
            System.out.println("null");
        }

    }


    public static void main(String[] args) {

        SinglyLinkedList list1 = new SinglyLinkedList();

        list1.insert(10);
        list1.insert(20);
        list1.insert(30);

        System.out.println("Singly Linked List:");
        list1.printList();
    }
}