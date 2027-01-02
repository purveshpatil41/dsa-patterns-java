import java.lang.Math;
class Solution {
    public boolean checkValidGrid(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0) {
            return false;
        }
        int[][] pos = new int[n * n][2];

        // Store coordinates
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                int num = grid[i][j];

                pos[num][0] = i;
                pos[num][1] = j;
            }
        }

        return check(pos, 0, n * n);
    }

    boolean check(int[][] pos, int curr, int total) {
        if (curr == total - 1)
            return true;

        int prevRow = pos[curr][0];
        int prevCol = pos[curr][1];

        int nextRow = pos[curr + 1][0];
        int nextCol = pos[curr + 1][1];

        int rowDiff = Math.abs(nextRow - prevRow);
        int colDiff = Math.abs(nextCol - prevCol);

        if (!((rowDiff == 2 && colDiff == 1) ||
                (rowDiff == 1 && colDiff == 2))) {

            return false;
        }
        return check(pos, curr + 1, total);
    }
}