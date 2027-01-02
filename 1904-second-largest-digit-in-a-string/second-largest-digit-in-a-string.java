class Solution {
    public int secondHighest(String s) {
        // TreeSet<Integer> set = new TreeSet<>();

        // for (int i = 0; i < s.length(); i++) {
        //     char c = s.charAt(i);

        //     if (Character.isDigit(c)) {
        //         set.add(c - '0');
        //     }
        // }

        // //if set k size is < 2 then there is no sec largest if there exist only 1 ele in set
        // if (set.size() < 2) {
        //     return -1;
        // }

        // // {1, 2, 3}
        // ArrayList<Integer> li = new ArrayList<>(set);
        // return li.get(li.size() - 2);

        // Optimal Approach 
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (Character.isDigit(c)) {

                int digit = c - '0';

                if (digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                } 
                else if (digit < largest &&
                        digit > secondLargest) {

                    secondLargest = digit;
                }
            }
        }

        return secondLargest;

    }
}