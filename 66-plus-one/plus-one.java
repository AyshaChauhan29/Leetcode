class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        for(int i=n-1; i>=0; i--){
            //if last digit is not 9 then inc++ it by 1 and return the arr
            if(digits[i] != 9) {            
                digits[i]++;
                return digits;
            }
            //else if last digit is 9 then place 0 there;
            digits[i] = 0;
        }

        //for the case when all ele in arr are 9,9,9,9,..
        int[] ans = new int[n+1];    //for 1 to place
        ans[0] = 1;
        return ans;
    }
}