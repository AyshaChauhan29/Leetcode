class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;

        // int[] ans = new int[n];
        // int j = 0;

        // for(int i=0; i<n; i++){
        //     if(nums[i] == 0){
        //         ans[j] = 0;
        //         j++;
        //     } 
        // }

        // for(int i=0; i<n; i++){
        //     if(nums[i] == 1){
        //         ans[j] = 1;
        //         j++;
        //     } 
        // }

        // for(int i=0; i<n; i++){
        //     if(nums[i] == 2){
        //         ans[j] = 2;
        //         j++;
        //     } 
        // }

        // for(int i=0; i<n; i++){
        //     nums[i] = ans[i];
        // }

         for(int i=0; i<n-1; i++){
            for(int j=0; j<n-i-1; j++){
                if(nums[j] > nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
         }
    }
}