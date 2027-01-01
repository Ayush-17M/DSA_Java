package Day1_Jan1;

public class Q4_Max_Product_Subarray {

    class Solution {
        public int maxProduct(int[] nums) {        // nums = {-2, 3, -4}
            int n = nums.length;                   // 3

            int maxProduct = nums[0];             // -2 -> 6
            int minProduct = nums[0];             // -2 -> -6
            int ans = nums[0];                    // -2 -> 6 -> 24

            for(int i = 1; i < n; i++) {          // i=0, 1, 2
                int ele  = nums[i];               //  3 -> -4

                if(ele < 0) {                    // ele < 0 -> F -> T (Swapping)
                    int temp = maxProduct;       // 6
                    maxProduct = minProduct;     // -6
                    minProduct = temp;           //  6
                }

                         //-2 -> 3 -> -4, -2*-2 -> 3*2 -> -4*-6
                maxProduct = Math.max(ele, ele * maxProduct);  // 2 -> 6 -> 24
                minProduct = Math.min(ele, ele * minProduct);  // -2 -> -6 -> -24

                ans = Math.max(ans, maxProduct);              // 2 -> 6 -> 24
            }
            return ans; // 24
        }
    }
}
