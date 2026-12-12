class Solution {
    public long maxProduct(int[] nums) {
        Queue<Long> heap = new PriorityQueue<>();
        int n = nums.length;
        for (int i=0; i<n; i++)
        {
            long x = Math.abs(nums[i]);
            heap.offer(x);
            if (heap.size()>2)
            {
                heap.poll();
            }
        }
        long pref = heap.poll()*heap.poll();
        long result = pref*100000;
        result = Math.max(result, pref*(-100000));
        return result;
    }
}