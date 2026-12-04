class Solution {
    public int firstMatchingIndex(String s) {
        int low = 0;
        int high = s.length()-1;
        int ans = -1;

        while(low <= high) {
            if(s.charAt(low) == s.charAt(high)) {
                ans = low;
                break;
            }

            low++;
            high--;
        }
        return ans;
    }
}