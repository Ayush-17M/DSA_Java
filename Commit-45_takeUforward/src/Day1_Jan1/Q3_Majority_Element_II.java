package Day1_Jan1;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Q3_Majority_Element_II {

    class Solution {
        public List<Integer> majorityElementTwo(int[] nums) {
            int n = nums.length;
            List<Integer> list = new ArrayList<>();

            Arrays.sort(nums);

            int ele = nums[0];
            int count = 0;
            for(int i = 0; i < n; i++) {
                if(ele == nums[i]) {
                    count++;
                }
                else {
                    ele = nums[i];
                    count = 1;
                }
                if(count > (n/3) && !list.contains(ele)){
                    list.add(ele);
                }
            }
            return list;
        }
    }
}
