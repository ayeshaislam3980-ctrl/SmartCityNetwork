
package smartcitynetwork;

import java.util.ArrayList;

public class MinHeap {

    public static class HeapNode {
        int vertex;
        double distance;

        public HeapNode(int vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    private ArrayList<HeapNode> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void insert(int vertex, double distance) {

        HeapNode node = new HeapNode(vertex, distance);
        heap.add(node);

        int current = heap.size() - 1;

        while (current > 0) {

            int parent = (current - 1) / 2;

            if (heap.get(parent).distance <=
                    heap.get(current).distance) {
                break;
            }

            swap(parent, current);
            current = parent;
        }
    }

    public HeapNode extractMin() {

        if (heap.isEmpty()) {
            return null;
        }

        HeapNode minimum = heap.get(0);
        HeapNode last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {

            heap.set(0, last);
            heapifyDown(0);
        }

        return minimum;
    }

    private void heapifyDown(int index) {

        int smallest = index;

        while (true) {

            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < heap.size() &&
                    heap.get(left).distance <
                    heap.get(smallest).distance) {
                smallest = left;
            }

            if (right < heap.size() &&
                    heap.get(right).distance <
                    heap.get(smallest).distance) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {

        HeapNode temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void displayHeap() {

        System.out.println("\nMin-Heap:");

        for (HeapNode node : heap) {
            System.out.println(
                    "Vertex: " + node.vertex
                    + " | Distance: " + node.distance
            );
        }
    }
}
