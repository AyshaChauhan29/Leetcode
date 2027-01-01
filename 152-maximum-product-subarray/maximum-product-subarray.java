class Solution {
    public int maxProduct(int[] nums) {
        int currMax = nums[0];
        int currMin = nums[0];
        int maxProd = nums[0];

        for(int i=1; i<nums.length; i++){
            int a = nums[i];
            int b = currMax * nums[i];
            int c = currMin * nums[i];

            currMax = Math.max(a, Math.max(b, c));
            currMin = Math.min(a, Math.min(b, c));

            maxProd = Math.max(maxProd, currMax);
        }
        return maxProd;
    }
}