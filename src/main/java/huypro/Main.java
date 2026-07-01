package huypro;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        //Lesson 1: Find the Kth largest element in an array
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 1;
        int result = findKthLargest(nums, k);
        System.out.println("The " + k + "th largest element is: " + result);
        //Lesson 2: Merge K sorted arrays
        int[][] arrays = {
                {1,4,7},
                {2,5,8},
                {3,6,9}
        };

        System.out.println(merge(arrays));

    }
    public static int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {

            maxHeap.offer(num);

            if (maxHeap.size() > k) {
                maxHeap.poll();
                System.out.println("Heap after polling: " + maxHeap);
            }
        }

        return maxHeap.peek();
    }
    public static List<Integer> merge(int[][] arrays) {

        PriorityQueue<Node> minHeap =
                new PriorityQueue<>((a, b) -> a.value - b.value);

        List<Integer> result = new ArrayList<>();

        // Add the first element of each array
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) {
                minHeap.offer(new Node(arrays[i][0], i, 0));
            }
        }

        while (!minHeap.isEmpty()) {

            Node current = minHeap.poll();

            result.add(current.value);

            if (current.index + 1 < arrays[current.array].length) {

                minHeap.offer(
                        new Node(
                                arrays[current.array][current.index + 1],
                                current.array,
                                current.index + 1
                        )
                );
            }
        }

        return result;
    }

}