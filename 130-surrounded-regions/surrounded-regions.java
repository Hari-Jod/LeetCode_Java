class Solution {
    public void solve(char[][] board) {
        int nr = board.length;
        int nc = board[0].length;
        for (int j = 0; j < nc; j++) {
            if(board[0][j] == 'O')
                dfs(board, 0, j, nr, nc);
            if(board[nr - 1][j] == 'O')
                dfs(board, nr - 1, j, nr, nc);
        }
        for (int i = 0; i < nr; i++) {
            if(board[i][0] == 'O')
                dfs(board, i, 0, nr, nc); 
            if(board[i][nc - 1] == 'O')
                dfs(board, i, nc - 1, nr, nc);
            }
        for (int i = 0; i < nr; i++) {
            for(int j = 0; j < nc; j++) {
                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                if(board[i][j] == 'V') {
                    board[i][j] = 'O';
                }
            }
        }  
    }          
    public void dfs(char[][] board, int r, int c, int nr, int nc) {
        if (r < 0 || r > nr - 1 || c < 0 || c > nc - 1 || board[r][c] != 'O') {
            return;
        }
        board[r][c] = 'V';
        dfs(board, r, c + 1, nr, nc);
        dfs(board, r + 1, c, nr, nc);
        dfs(board, r, c - 1, nr, nc);
        dfs(board, r - 1, c, nr, nc);
    }
}