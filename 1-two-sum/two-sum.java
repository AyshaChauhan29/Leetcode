class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int n = nums.length;
        // int[] ans = new int[2];
        // Arrays.sort(nums);

        // int low = 0;
        // int high = n-1;

        // while(low <= high){
        //     if(nums[low] + nums[high] == target){
        //         ans[0] = low;
        //         ans[1] = high; 

        //         low++;
        //         high--;
        //     }
        //     else if(nums[low] + nums[high] > target){
        //         high--;
        //     }else{
        //         low++;
        //     }
        // }
        // return ans;

        int n = nums.length;

        int[] ans = new int[2];

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(nums[i] + nums[j] == target) {
                    ans[0] = i;
                    ans[1] = j;
                    break;
                }
            }
        }
        return ans;
    }
}