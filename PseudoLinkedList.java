/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pseudolinkedlist;

import java.util.Arrays;
/**
 *
 * @author Admin
 */
public class PseudoLinkedList {
    private int[] elements;
    private int size;

    public PseudoLinkedList() {
        elements = new int[5]; // Initial capacity of 5
        size = 0;
    }

    public void add(int value) {
        if (size == elements.length) {
            // Resize the array (double the capacity)
            int[] newElements = new int[elements.length * 2];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[i];
            }
            elements = newElements;
        }
        elements[size] = value;
        size++;
        System.out.println(value + " added!");
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("List is empty!");
        }
        return elements[0];
    }

    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("List is empty!");
        }
        int first = elements[0];
        for (int i = 0; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        size--;
        return first;
    }

    public int pop() {
        if (size == 0) {
            throw new IllegalStateException("List is empty!");
        }
        int last = elements[size - 1];
        size--;
        return last;
    }

    public void display() {
        System.out.print("List: [");
        for (int i = 0; i < size; i++) {
            System.out.print(elements[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        PseudoLinkedList list = new PseudoLinkedList();

        list.add(30);
        list.add(10);
        list.add(50);
        list.display();

        System.out.println("Peek: " + list.peek());
        System.out.println("Poll: " + list.poll());
        list.display();

        System.out.println("Pop: " + list.pop());
        list.display();
    }
}