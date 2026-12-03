class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int[] vis=new int[adj.size()];
        int[]parent =new int[adj.size()];
        Arrays.fill(parent,-1);
        for(int i=0;i<adj.size();i++){
            if (vis[i] == 0) {
             if (dfs(i, vis, parent, adj)) {
                return true;
                           }
                       }
        }
        return false;
        
    }
    public boolean dfs(int start,int[]vis,int[] parent,ArrayList<ArrayList<Integer>> adj){
        vis[start]=1;
        for(int neigh :adj.get(start)){
            if(vis[neigh]==0){
                parent[neigh]=start;
                if (dfs(neigh, vis, parent, adj)) {
                                   return true;
                               }
            }
            else if (neigh != parent[start]) {
                           return true;
                       }
        }
        return false;
    }
}