package com.code.algo.DataStructures;

import java.util.HashMap;
import java.util.Map;

/**
 * criar um mtodo para clonar uma lista encadeada
 *
 */
class Node {
    int valor;
    Node next;
    Node random;
}

class Main {

    public static void main(String[] args) {

        Node n1 = new Node();
        n1.valor = 1;

        Node n2 = new Node();
        n2.valor = 2;

        Node n3 = new Node();
        n3.valor = 3;

        // Liga os nós com next
        n1.next = n2;
        n2.next = n3;

        // Define os ponteiros random
        n1.random = n3; // 1 -> 3
        n2.random = n1; // 2 -> 1
        n3.random = n2; // 3 -> 2

        // Clona a lista
        Main main = new Main();
        Node cloneHead = main.cloneList(n1);

        // Imprime a lista original e a clonada
        System.out.println("Lista original:");
        main.printList(n1);

        System.out.println("\nLista clonada:");
        main.printList(cloneHead);

    }

    // Impressão da lista com os ponteiros random
    void printList(Node head) {
        Node current = head;
        while (current != null) {
            String randomVal = (current.random != null) ? String.valueOf(current.random.valor) : "null";
            System.out.println("Valor: " + current.valor + ", Random -> " + randomVal);
            current = current.next;
        }
    }

    // First Solution
    Node cloneList(Node head) {
        if (head != null) {
            Node cloneHead = new Node();
            cloneHead.valor = head.valor;
            Node current = head.next;
            Node lastNode = cloneHead;
            while (current != null) {
                Node newNode = new Node();
                newNode.valor = current.valor;
                lastNode.next = newNode;
                lastNode = lastNode.next;
                current = current.next;
            }
            current = head;
            Node currentClone = cloneHead;
            while (current != null) {
                currentClone.random = searchRandom(cloneHead, current.random.valor);
                currentClone = currentClone.next;
                current = current.next;
            }
            return cloneHead;
        }
        return null;
    }

    Node searchRandom(Node head, int valor) {
        Node node = head;
        while (node != null) {
            if (node.valor == valor) {
                return node;
            } else {
                node = node.next;
            }
        }
        return null;
    }
}

class CloneNodeList {
    Node cloneList(Node head) {
        if (head == null) return null;

        // Passo 1: Intercalar nós originais e cópias
        Node current = head;
        while (current != null) {
            Node clone = new Node();
            clone.valor = current.valor;
            clone.next = current.next;
            current.next = clone;
            current = clone.next;
        }

        // Passo 2: Copiar os ponteiros random
        current = head;
        while (current != null) {
            if (current.random != null) {
                current.next.random = current.random.next;
            }
            current = current.next.next;
        }

        // Passo 3: Separar lista original da lista clonada
        current = head;
        Node cloneHead = head.next;
        Node cloneCurrent = cloneHead;

        while (current != null) {
            current.next = current.next.next;
            if (cloneCurrent.next != null) {
                cloneCurrent.next = cloneCurrent.next.next;
            }
            current = current.next;
            cloneCurrent = cloneCurrent.next;
        }

        return cloneHead;
    }
}

class CloneWithMap {

    Node cloneList(Node head) {
        if (head == null) return null;

        Map<Node, Node> nodeMap = new HashMap<>();

        // 1ª passagem: cria todos os nós clonados e guarda no mapa
        Node current = head;
        while (current != null) {
            nodeMap.put(current, new Node());
            nodeMap.get(current).valor = current.valor;
            current = current.next;
        }

        // 2ª passagem: configura os ponteiros next e random
        current = head;
        while (current != null) {
            Node clone = nodeMap.get(current);
            clone.next = nodeMap.get(current.next);     // pode ser null
            clone.random = nodeMap.get(current.random); // pode ser null
            current = current.next;
        }

        return nodeMap.get(head);
    }
}
