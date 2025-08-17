package com.code.algo.DataStructures;

class NodeA {
    String value;
    NodeA next;

    public NodeA(String val) {
        value = val;
        next = null;
    }
}

public class LinkedList {

    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertNodeToTail(new NodeA("A"));
        list.insertNodeToTail(new NodeA("B"));
        list.insertNodeToHead(new NodeA("C"));
        list.insertNodeToHead(new NodeA("D"));
        NodeA e = new NodeA("E");
        list.insertNodeToHead(e);
        list.insertNodeToTail(new NodeA("Z"));
        list.remove(e);

        list.printList(); // C -> A -> B -> null

        System.out.println("Head: " + list.Head().value); // C
        System.out.println("Tail: " + list.Tail().value); // B
    }

    private NodeA head;
    private NodeA tail;

    LinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insertNodeToTail(NodeA node) {
        if(isEmpty()) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }

    public void insertNodeToHead(NodeA node) {
        if(isEmpty()) {
            head = node;
            tail = node;
        }
        node.next = head;
        head = node;
    }

    public NodeA Head() {
        return this.head;
    }

    public NodeA Tail() {
        return this.tail;
    }

    public boolean isEmpty() {
        return head == null;
    }

    void printList() {
        NodeA current = head;
        while (current != null) {
            System.out.println(current.value);
            current = current.next;
        }
        System.out.println("null");
    }

    public boolean remove(NodeA node) {
        if (isEmpty() || node == null) return false;

        if (head == node) {
            head = head.next;
            if (head == null) tail = null; // If the list becomes empty
            return true;
        }

        NodeA current = head;
        while (current.next != null && current.next != node) {
            current = current.next;
        }

        if (current.next == null) return false; // Node not found

        current.next = current.next.next; // Remove the node
        if (current.next == null) tail = current; // Update tail if necessary
        return true;
    }
}
