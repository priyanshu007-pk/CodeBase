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