class Solution {
    public boolean containsDuplicate(int[] nums) {
        //METHOD 1
        // Arrays.sort(nums);

        // for(int i=0; i<nums.length-1; i++){
        //     if(nums[i] == nums[i+1]){
        //         return true;
        //     }
        // }
        // return false;


        //METHOD 2 --> USING HASHING
        HashSet<Integer> set = new HashSet<>();
        for(int ele : nums) {
            if(set.contains(ele)) return true;
            else set.add(ele);
        }
        return false;
    }
}