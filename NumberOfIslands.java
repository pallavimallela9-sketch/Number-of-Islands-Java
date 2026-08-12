public class NumberOfIslands {

    public static int numIslands(char[][] grid) {

        int islands = 0;

        for (int i = 0; i < grid.length; i++) {

            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == '1') {

                    islands++;

                    dfs(grid, i, j);
                }
            }
        }

        return islands;
    }

    public static void dfs(char[][] grid, int row, int col) {

        // Check boundaries
        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length ||
            grid[row][col] == '0') {
            return;
        }

        // Mark the current land as visited
        grid[row][col] = '0';

        // Move up
        dfs(grid, row - 1, col);

        // Move down
        dfs(grid, row + 1, col);

        // Move left
        dfs(grid, row, col - 1);

        // Move right
        dfs(grid, row, col + 1);
    }

    public static void main(String[] args) {

        char[][] grid = {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        };

        int result = numIslands(grid);

        System.out.println("Number of Islands: " + result);
    }
}
