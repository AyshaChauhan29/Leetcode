class Solution {

    public void reverse(int[] nums, int low, int high){
        while(low < high){
            int temp = nums[low];
            nums[low] = nums[high];
            nums[high] = temp;

            low++;
            high--;
        }
    }

    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int pivot = -1;

        //find the breakpoint or pivot
        for(int i=n-2; i>=0; i--){
            if(nums[i] < nums[i+1]){
                pivot = i;
                break;
            }
        }

        //if there is no pivot, means already sorted (greater permutation) simply reverse it
        if(pivot == -1){
            reverse(nums, 0, n-1);
            return;
        }

        //find next smaller greater ele 
        for(int i=n-1; i>pivot; i--){
            if(nums[i] > nums[pivot]){
                //swap
                int temp = nums[i];
                nums[i] = nums[pivot];
                nums[pivot] = temp;

                break;
            }
        }

        //reverse the remaining ele
        reverse(nums, pivot+1, n-1);
    }
}