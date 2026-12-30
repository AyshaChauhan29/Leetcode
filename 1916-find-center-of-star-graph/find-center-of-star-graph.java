class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;

        // int[] indeg = new int[n+1];
        // int[] outdeg = new int[n+1];

        // for(int[] e : edges){
        //     indeg[e[1]]++;
        //     outdeg[e[0]]++;
        // }

        // for(int i=0; i<=n; i++){
        //     if(indeg[i] == n-1 && outdeg[i] == 0) return i;
        // }
        // return -1;

        for (int[] e : edges) {
            int a = edges[0][0];
            int b = edges[0][1];
            int c = edges[1][0];
            int d = edges[1][1];

            if(a == c || a == d) return a;
            else return b;
        }
        return -1;
    }
}