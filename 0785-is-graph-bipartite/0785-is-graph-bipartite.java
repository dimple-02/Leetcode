class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        Arrays.fill(color,-1);
        
        for(int i =0;i< graph.length;i++){
            if(color[i]==-1){
                if(!dfs(color,i,graph,-1)) return false;
            }
        }
        return true;
    }
    boolean dfs(int[] color, int node, int[][] graph, int parent){
        if(parent!=-1)color[node]=1-color[parent];
        else color[node]=0;
        for(int neigh : graph[node]){
            if(color[neigh]==-1){
                if(!dfs(color,neigh,graph,node)) return false;
            }
            else if(color[neigh]==color[node]){
                return false;
            }
        }
        return true;
    }
}
