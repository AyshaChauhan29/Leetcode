class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                set.add(c - '0');
            }
        }

        if (set.size() < 2) {
            return -1;
        }

        // {1, 2, 3}
        ArrayList<Integer> li = new ArrayList<>(set);
        return li.get(li.size() - 2);

    }
}