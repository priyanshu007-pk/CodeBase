# Undirected Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with   V   vertices numbered from   0   to   V - 1 , represented by an adjacency list   adj[][] , where adj[u] contains all vertices adjacent to vertex u, find if the graph contains a cycle.

Return true if the graph contains a cycle; otherwise, return false.

  Note:   The graph may consist of multiple connected components.

 **Examples:** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3], [2]]
Output: true
Explanation: 

1 -> 2 -> 0 -> 1 is a cycle.

```

```
Input: adj[][] = [[1], [0, 2], [1, 3], [2]]
Output: false
Explanation: 

No cycle in the graph.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T05:23:57.171Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)