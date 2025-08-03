public class RuleEngine {
    private int winCondition; 

    
    public RuleEngine(int winCondition) {
        this.winCondition = winCondition;
    }

    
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

        // Check rows
        for (int r = 0; r < rows; r++) {
            if (checkLine(board, r, 0, 0, 1, symbol)) {
                return true;
            }
        }

        // Check columns
        for (int c = 0; c < cols; c++) {
            if (checkLine(board, 0, c, 1, 0, symbol)) {
                return true;
            }
        }

        // Check diagonals
        if (checkLine(board, 0, 0, 1, 1, symbol)) {
            return true;
        }

        if (checkLine(board, 0, cols - 1, 1, -1, symbol)) {
            return true;
        }

        return false;
    }

   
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
                consecutiveCount = 0; 
            }

            row += rowDir;
            col += colDir;
        }

        return false;
    }
}
