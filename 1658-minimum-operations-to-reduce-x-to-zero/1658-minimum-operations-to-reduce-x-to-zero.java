class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length, sum = 0;
        for(int num : nums) sum += num;
        
        int k = sum - x, currentSum = 0, longestSubArr = 0;
        if(k == 0) return n;
        int i = 0;
        for(int j = 0; j < n; ++j) {
            currentSum += nums[j];
            if(currentSum > k)
                while(currentSum > k && i <= j) {
                    currentSum -= nums[i];
                    i++;
                }
            if(currentSum == k)
                longestSubArr = Math.max(longestSubArr, j - i + 1);
        }
        return longestSubArr == 0 ? -1 : n - longestSubArr;
    }
}