/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package heap.heap2;

/**
 *
 * @author SEVA
 */
import java.util.Scanner;

class MaxHeap {
    private int[] heap;
    private int size;
    private int capacity;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int leftChild(int i) {
        return 2 * i + 1;
    }

    private int rightChild(int i) {
        return 2 * i + 2;
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    // INSERT
    public void insert(int value) {
        if (size == capacity) {
            System.out.println("Heap penuh!");
            return;
        }

        heap[size] = value;
        int current = size;
        size++;

        while (current > 0 && heap[current] > heap[parent(current)]) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    // EXTRACT MAX
    public int extractMax() {
        if (size <= 0) {
            System.out.println("Heap kosong!");
            return -1;
        }

        if (size == 1) {
            size--;
            return heap[0];
        }

        int root = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapify(0);

        return root;
    }

    // HEAPIFY DOWN
    private void heapify(int i) {
        int largest = i;
        int left = leftChild(i);
        int right = rightChild(i);

        if (left < size && heap[left] > heap[largest])
            largest = left;

        if (right < size && heap[right] > heap[largest])
            largest = right;

        if (largest != i) {
            swap(i, largest);
            heapify(largest);
        }
    }

    // DISPLAY
    public void display() {
        if (size == 0) {
            System.out.println("Heap kosong!");
            return;
        }

        System.out.print("Isi Heap: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}

// MAIN CLASS
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan kapasitas heap: ");
        int kapasitas = sc.nextInt();

        MaxHeap heap = new MaxHeap(kapasitas);

        int pilihan;

        do {
            System.out.println("\n=== MENU MAX HEAP ===");
            System.out.println("1. Insert");
            System.out.println("2. Extract Max");
            System.out.println("3. Tampilkan Heap");
            System.out.println("4. Exit");
            System.out.print("Pilih: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nilai: ");
                    int nilai = sc.nextInt();
                    heap.insert(nilai);
                    break;

                case 2:
                    int max = heap.extractMax();
                    if (max != -1)
                        System.out.println("Nilai terbesar: " + max);
                    break;

                case 3:
                    heap.display();
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 4);

        sc.close();
    }
}

