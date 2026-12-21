class Solution {
    public int reverseDegree(String s) {
        int prod = 1;
        int sum = 0;

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            int revPosOfChar = 'z' - c + 1;

            prod *= revPosOfChar * (i + 1);
            sum += prod;

            prod = 1;
        }
        return sum;
    }
}