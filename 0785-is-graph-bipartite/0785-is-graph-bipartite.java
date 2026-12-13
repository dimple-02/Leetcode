class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] visited = new int[graph.length];
        Arrays.fill(visited,-1);
        Queue<Integer> q = new LinkedList<>();
        
        for(int i =0;i< graph.length;i++){
            if(visited[i]==-1)
            {q.add(i);
            visited[i]=0;}
            while(!q.isEmpty()){   
                int node =q.poll();
                for(int neigh : graph[node]){
                    if(visited[neigh]==-1){
                        visited[neigh]=1-visited[node];
                        q.add(neigh);
                    }
                    else if(visited[neigh]==visited[node]){
                        return false;
                    }
                }
            }
        }
            return true;
    }
}
