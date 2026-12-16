
class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        Queue<Integer> q = new LinkedList<>();
        boolean[] vis = new boolean[n * n + 1];

        q.add(1);
        vis[1] = true;
        int moves = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            while (size-- > 0) {
                int cur = q.poll();

                if (cur == n * n) return moves;

                for (int d = 1; d <= 6 && cur + d <= n * n; d++) {
                    int pos = cur + d;
                    int r = n - 1 - (pos - 1) / n;
                    int c = (pos - 1) % n;

                    if (((n - 1 - r) % 2) == 1)
                        c = n - 1 - c;

                    if (board[r][c] != -1)
                        pos = board[r][c];

                    if (!vis[pos]) {
                        vis[pos] = true;
                        q.add(pos);
                    }
                }
            }
            moves++;
        }
        return -1;
    }
}
