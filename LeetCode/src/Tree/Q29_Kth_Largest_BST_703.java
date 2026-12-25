package Tree;

import java.util.PriorityQueue;

public class Q29_Kth_Largest_BST_703 {
    class KthLargest {

        // By default, PriorityQueue stores elements in ascending priority order.
//That means the smallest element always stays at the top.
        PriorityQueue<Integer> pq;
        int k;

        public KthLargest(int k, int[] nums) {
            this.k = k;
            pq = new PriorityQueue<>();

            for(int num: nums) {
                add(num);
            }

        }

        public int add(int val) {
            pq.offer(val);

            if(pq.size() > k) {
                pq.poll();
            }

            return pq.peek();
        }
    }

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */

}
