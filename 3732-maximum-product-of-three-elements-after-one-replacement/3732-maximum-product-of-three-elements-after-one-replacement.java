class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        for (int i=0; i<n; i++)
        {
            nums[i] = Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        long pref = (long)nums[n-1]*nums[n-2];
        long result = pref*100000;
        result = Math.max(result, pref*(-100000));
        return result;
    }
}