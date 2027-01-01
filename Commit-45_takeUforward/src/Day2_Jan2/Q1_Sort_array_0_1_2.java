package Day2_Jan2;

public class Q1_Sort_array_0_1_2 {
    class Solution {
        public void sortZeroOneTwo(int[] nums) {
            // Method 1:
            int low = 0;
            int mid = 0;
            int high = nums.length-1;

            while(mid <= high) {
                if(nums[mid] == 0){
                    // swapping with low
                    int temp = nums[mid];
                    nums[mid++] = nums[low];
                    nums[low++] = temp;
                }
                else if(nums[mid] == 1){
                    mid++;
                }
                else{             // nums[mid] == 2
                    // swapping with high
                    int temp = nums[mid];
                    nums[mid] = nums[high];
                    nums[high--] = temp;
                }
            }

            // Method 2:
            // int count0 = 0;
            // int count1 = 0;
            // int count2 = 0;

            // for(int i = 0; i < nums.length; i++){
            //     if(nums[i] == 0){
            //         count0++;
            //     }
            //     else if(nums[i] == 1) {
            //         count1++;
            //     }
            //     else{
            //         count2++;
            //     }
            // }

            // for(int j = 0; j < nums.length; j++){
            //     if(count0 > 0){
            //         nums[j] = 0;
            //         count0--;
            //     }
            //     else if(count1 > 0){
            //         nums[j] = 1;
            //         count1--;
            //     }
            //     else{
            //         nums[j] = 2;
            //         count2--;
            //     }
            // }

        }
    }
}
