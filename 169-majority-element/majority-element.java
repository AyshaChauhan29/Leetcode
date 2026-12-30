class Solution {
    public int majorityElement(int[] nums) {
        // int cand = 0;
        // int count = 0;

        // for(int i=0; i<nums.length; i++){
        //     if(count == 0) {
        //         cand = nums[i];
        //     }

        //     if(nums[i] == cand) count++;
        //     else count--;
        // }
        // return cand;


        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele : nums){
            map.put(ele, map.getOrDefault(ele, 0)+1);
        }

        for(int key : map.keySet()){
            if(map.get(key) > nums.length/2) return key;
        }
        return -1;
    }
}