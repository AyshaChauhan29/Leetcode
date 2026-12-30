class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        // int[] ans = new int[2];

        // for(int i=0; i<n-1; i++){
        //     for(int j=i+1; j<n; j++){
        //         if(nums[i] + nums[j] == target) {
        //             ans[0] = i;
        //             ans[1] = j;
        //             break;
        //         }
        //     }
        // }
        // return ans;


        //optimized Approach using hashmap
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            int x = target - nums[i];

            if(map.containsKey(x)){
               return new int[]{map.get(x), i};
            }

            map.put(nums[i], i);
        }
        return new int[]{};
    }
}