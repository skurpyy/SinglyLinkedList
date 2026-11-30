

class Node1<T>{
    T data;
    Node next;

    Node1<T>(int data) {
        this.data = data;
        this.next = null;

    }
}




class SinglyLinkedList {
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

    class Example2 {
        public static void main(String[] args) {

        }
    }