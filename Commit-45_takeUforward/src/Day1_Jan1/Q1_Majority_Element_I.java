package Day1_Jan1;

public class Q1_Majority_Element_I {

    class Solution {
        public int majorityElement(int[] nums) {
            int n = nums.length;

            int x = nums[0];
            int count = 1;

            for(int i = 1; i < n; i++) {
                if(count == 0) {
                    x = nums[i];
                }
                if(x == nums[i]) {
                    count++;
                }else{
                    count--;
                }
            }
            count = 0;
            for(int j = 0; j < n; j++) {
                if(x == nums[j]){
                    count++;
                }
            }
            return count > (n/2) ? x:-1;
        }
    }

}
