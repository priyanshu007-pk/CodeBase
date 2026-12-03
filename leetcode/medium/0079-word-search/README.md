# Word Search

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an `m x n` grid of characters `board` and a string `word`, return `true`  *if*  `word`  *exists in the grid*.

The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once.

 

Original
Java
 **Example 1:** 

```
Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
Output: true

```

 **Example 2:** 

```
Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
Output: true

```

 **Example 3:** 

```
Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
Output: false

```

 

 **Constraints:** 

- m == board.length
- n = board[i].length
- 1 <= m, n <= 6
- 1 <= word.length <= 15
- board and word consists of only lowercase and uppercase English letters.

 

 **Follow up:**  Could you use search pruning to make your solution faster with a larger `board`?

## Solution

**Language:** Java  
**Runtime:** 211 ms (beats 21.85%)  
**Memory:** 42.6 MB (beats 56.26%)  
**Submitted:** 2026-12-03T04:56:06.998Z  

```java
class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(i, j, 0, word, board, vis)) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean dfs(int i, int j, int k, String word,
                char[][] board, boolean[][] vis) {

        if (k == word.length()) {
            return true;
        }

        if (i < 0 || j < 0 || i >= board.length ||
            j >= board[0].length || vis[i][j] ||
            board[i][j] != word.charAt(k)) {
            return false;
        }

        vis[i][j] = true;

        boolean ans = dfs(i + 1, j, k + 1, word, board, vis) ||
                      dfs(i - 1, j, k + 1, word, board, vis) ||
                      dfs(i, j + 1, k + 1, word, board, vis) ||
                      dfs(i, j - 1, k + 1, word, board, vis);

        vis[i][j] = false;

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/word-search/)