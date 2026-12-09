class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Track whether a number (1-9) has been seen in each row, col, or 3x3 box
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];

                // Skip empty cells
                if (val == '.') {
                    continue;
                }

                // Convert char '1'-'9' to index 0-8
                int num = val - '1';
                // Calculate 3x3 sub-box index (0-8)
                int boxIndex = (r / 3) * 3 + (c / 3);

                // If already seen in current row, column, or box, it's invalid
                if (rows[r][num] || cols[c][num] || boxes[boxIndex][num]) {
                    return false;
                }

                // Mark number as seen
                rows[r][num] = true;
                cols[c][num] = true;
                boxes[boxIndex][num] = true;
            }
        }

        return true;
    }
}
