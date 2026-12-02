public class Q7_Max_Repeated_Subarray_718 {

    public int findLength(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int max = 0;

        int dp[][] = new int[n+1][m+1];

        for(int i = 1; i <= n; i++ ){
            for(int j = 1; j <= m; j++) {
                if(nums1[i-1] == nums2[j-1]) {

                    dp[i][j] = dp[i-1][j-1] + 1;
                }
                max = Math.max(dp[i][j], max);
            }
        }
        return max;
    }

//    public int findLength(int[] nums1, int[] nums2) {
//
//        int n1 = nums1.length;
//        int n2 = nums2.length;
//        int maxLen = 0;
//
//        for (int i = 0; i < n1; i++) {
//
//            for (int j = 0; j < n2; j++) {
//                int k = 0;
//                while ((i + k < n1) &&
//                        (j + k < n2) &&
//                        nums1[i + k] == nums2[j + k]) {
//                    k++;
//                }
//
//                maxLen = Math.max(maxLen, k);
//            }
//        }
//        return maxLen;
//    }
}
