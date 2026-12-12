class Solution {
    public long maxProduct(int[] nums) {
        long max1 = -1;
        long max2 = -1;
        int n = nums.length;
        for (int i=0; i<n; i++)
        {
            long x = Math.abs(nums[i]);
            if (x>=max1)
            {
                max2 = max1;
                max1 = x;
            }
            else if (x>=max2)
            {
                max2 = x;
            }
        }
        long pref = max1*max2;
        long result = pref*100000;
        result = Math.max(result, pref*(-100000));
        return result;
    }
}