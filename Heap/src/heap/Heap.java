/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package heap;

/**
 *
 * @author SEVA
 */
import java.util.ArrayList;
import java.util.List;

public class Heap {

    private List<Integer> heap;

    public Heap() {
        this.heap = new ArrayList<>();
    }

    public List<Integer> getHeap() {
        return new ArrayList<>(heap);
    }

    private int leftChild(int index) {
        return 2 * index + 1;
    }

    private int rightChild(int index) {
        return 2 * index + 2;
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private void swap(int index1, int index2) {
        int temp = heap.get(index1);
        heap.set(index1, heap.get(index2));
        heap.set(index2, temp);
    }

    public void insert(int value) {
        //menambah velue kedalam heap
        heap.add(value);
        //simpan index yang baru ditambah
        int current = heap.size() - 1;
        //swap selama value yang baru lebih besar dari parentnya
        while (current > 0 && heap.get(current) < heap.get(parent(current))){
//        while (current > 0 && heap.get(current) > heap.get(parent(current))) {
            swap(current, parent(current));
            current = parent(current);
        }
    } 
    

    public Integer remove() {
        //cek apakah heap kosong
        if (heap.size() == 0) {
            return null;
        }
        //cek ketika terisi 1
        if (heap.size() == 1) {
            return heap.remove(0);
        }
        //simpan index nilai terbesar
        int maxValue = heap.get(0);
        //swap
        heap.set(0, heap.remove(heap.size() - 1));
        sinkDown(0);

        return maxValue;
    }
    
    	private void sinkDown(int index) {
	    int left = leftChild(index);
	    int right = rightChild(index);
	    int largest = index;
	
	    //ambil large kiri
//	    if (left < heap.size() && heap.get(left) > heap.get(largest)) {
//	        largest = left;
//	    }
            if (left < heap.size() && heap.get(left) < heap.get(largest)) {
	        largest = left;
	    }
	
	    //ambil large kanan
//	    if (right < heap.size() && heap.get(right) > heap.get(largest)) {
//	        largest = right;
//	    }
            if (right < heap.size() && heap.get(right) < heap.get(largest)) {
	        largest = right;
	    }
	
	    //proses penyesuaian nilai
	    if (largest != index) {
	        swap(index, largest);
	        sinkDown(largest);
	    }
	}
}

	class HeapMain {
	    public static void main(String[] args) {
	        Heap heap = new Heap();
	
	        heap.insert(95);
	        heap.insert(75);
	        heap.insert(80);
	        heap.insert(55);
	        heap.insert(60);
	        heap.insert(50);
	        heap.insert(65);
	
	        System.out.println(heap.getHeap());
	
	        heap.remove();
	
	        System.out.println(heap.getHeap());
	
	        heap.remove();
	
	        System.out.println(heap.getHeap());
	    }
	}
