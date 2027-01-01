package Day2_Jan2;

public class Q3_Next_Permutation {
    class Solution {
        public void nextPermutation(int[] nums) {
            // Your code goes here
            int id = -1;
            int n = nums.length;

            // Find the breakpoint
            for(int i = n - 2; i >= 0; i--){
                if(nums[i] < nums[i+1]){
                    id = i;
                    break;
                }
            }

            // If no breakpoint then return
            if(id == -1){
                reverseArray(nums, 0, n-1);
                return;
            }

            // Find the rightmost grater element and swapping
            for(int i = n-1; i > id; i--){
                if(nums[i] > nums[id]){
                    // swapping
                    int temp = nums[i];
                    nums[i] = nums[id];
                    nums[id] = temp;
                    break;
                }
            }
            // Reverse the suffix
            reverseArray(nums, id+1, n-1);
        }
        private void reverseArray(int[] arr, int start, int end){
            while(start < end){
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                start++;
                end--;
            }

        }
    }
}