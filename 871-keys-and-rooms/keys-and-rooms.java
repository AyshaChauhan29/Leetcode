class Solution {

    // Usiing DFS Approach
    public void helper(int idx, List<List<Integer>> rooms, boolean[] visited){
        visited[idx] = true;

        for(int key : rooms.get(idx)){
            if(visited[key] == false){
                helper(key, rooms, visited);
            }
        }
    }


    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();

        boolean[] visited = new boolean[n];
        
        // helper(0, rooms, visited);

        // for(int i=0; i<n; i++){
        //     if(visited[i] == false) return false;
        // }
        // return true;

        
        //USING BFS Approach
        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        visited[0] = true;

        int count = 1;

        while(!q.isEmpty()){

            int node = q.poll();

            for(int key : rooms.get(node)){

                if(!visited[key]){

                    visited[key] = true;
                    q.offer(key);
                    count++;
                }
            }
        }

        return count == n;
    }
}