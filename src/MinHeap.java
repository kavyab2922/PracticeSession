import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Integer> list;

    public MinHeap() {
        list = new ArrayList<>();
    }

    // Insert into heap
    public void insert(int value) {
        list.add(value);
        upHeap(list.size() - 1);
    }

    // Move element upward
    private void upHeap(int index) {
        if (index == 0) {
            return;
        }

        int parent = (index - 1) / 2;

        if (list.get(index) < list.get(parent)) {
            swap(index, parent);
            upHeap(parent);
        }
    }

    // Remove minimum element
    public int remove() {
        if (list.isEmpty()) {
            throw new RuntimeException("Heap is empty");
        }

        int temp = list.get(0);

        int last = list.remove(list.size() - 1);

        if (!list.isEmpty()) {
            list.set(0, last);
            downHeap(0);
        }

        return temp;
    }

    // Move element downward
    private void downHeap(int index) {

        int min = index;

        int left = 2 * index + 1;
        int right = 2 * index + 2;

        if (left < list.size() && list.get(left) < list.get(min)) {
            min = left;
        }

        if (right < list.size() && list.get(right) < list.get(min)) {
            min = right;
        }

        if (min != index) {
            swap(min, index);
            downHeap(min);
        }
    }

    private void swap(int first, int second) {
        int temp = list.get(first);
        list.set(first, list.get(second));
        list.set(second, temp);
    }

    public void display() {
        System.out.println(list);
    }

    public static void main(String[] args) {

        MinHeap heap = new MinHeap();

        heap.insert(8);
        heap.insert(7);
        heap.insert(9);
        heap.insert(10);
        heap.insert(11);
        heap.insert(12);
        heap.insert(13);
        heap.insert(14);
        heap.insert(5);

        System.out.println("Heap:");
        heap.display();

        System.out.println("Removed: " + heap.remove());

        System.out.println("After removal:");
        heap.display();
    }
}