public class Board {
    private String[][] grid;

    public Board(int rows, int cols) {
        grid = new String[rows][cols];
        initializeBoard();
    }

    
    public void initializeBoard() {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                grid[r][c] = "";
            }
        }
    }

    public boolean isCellEmpty(int row, int col) {
        return grid[row][col].isEmpty();
    }

    public void setCell(int row, int col, String symbol) {
        grid[row][col] = symbol;
    }

    public String getCell(int row, int col) {
        return grid[row][col];
    }

    public int getRows() {
        return grid.length;
    }

    public int getCols() {
        return grid[0].length;
    }
}
