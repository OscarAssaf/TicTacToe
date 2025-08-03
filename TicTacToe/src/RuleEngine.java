public class RuleEngine {
    private int winCondition; //Number of symbols in a row to win

    public RuleEngine(int winCondition) {
        this.winCondition = winCondition;
    }

   //Default constructor of win critera with 3 as the base
    public RuleEngine() {
        this(3); 
    }

    
    public void setWinCondition(int winCondition) {
        this.winCondition = winCondition;
    }

    public int getWinCondition() {
        return winCondition;
    }

    public boolean checkWin(Board board, String symbol) {
        int rows = board.getRows();
        int cols = board.getCols();

        // Check rows for win
        for (int r = 0; r < rows; r++) {
            if (checkLine(board, r, 0, 0, 1, symbol)) {
                return true;
            }
        }

        // Check columns for win
        for (int c = 0; c < cols; c++) {
            if (checkLine(board, 0, c, 1, 0, symbol)) {
                return true;
            }
        }

        // Check diagonals for win
        if (checkLine(board, 0, 0, 1, 1, symbol)) {
            return true;
        }

        if (checkLine(board, 0, cols - 1, 1, -1, symbol)) {
            return true;
        }

        return false;
    }

    // Helper method to check the cells for the same symbol
    private boolean checkLine(Board board, int startRow, int startCol, int rowDir, int colDir, String symbol) {
        int consecutiveCount = 0;
        int row = startRow;
        int col = startCol;

        while (row >= 0 && row < board.getRows() && col >= 0 && col < board.getCols()) {
            if (board.getCell(row, col).equals(symbol)) {
                consecutiveCount++;
                if (consecutiveCount == winCondition) { 
                    return true;
                }
            } else {
                consecutiveCount = 0; // Reset count if symbol does not match
            }

            row += rowDir;
            col += colDir;
        }

        return false;
    }
}
