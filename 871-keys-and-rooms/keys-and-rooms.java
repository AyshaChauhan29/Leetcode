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
        
        helper(0, rooms, visited);

        for(int i=0; i<n; i++){
            if(visited[i] == false) return false;
        }
        return true;
    }
}