import java.util.List;
import java.util.ArrayList;

public class Controller {
    private List<Player> players;
    private int currentPlayerI;
    private Board board;
    private List<View> views;
    private RuleEngine ruleEngine;

    public int getPlayerI(){
    return currentPlayerI;	
    }
    
    
    public Controller(int numPlayers, int rows, int cols, int winCondition) {
        players = new ArrayList<>();
        views = new ArrayList<>();
     
        for (int i = 1; i <= numPlayers; i++) {
            players.add(new Player("P" + i)); 
        }

        currentPlayerI = 0; 
        board = new Board(rows, cols);  
        ruleEngine = new RuleEngine(winCondition); 
    }

   
    public void addViewForPlayer(View view) {
        views.add(view);
    }

    public void handleButtonClick(int row, int col, View playerView) {
        Player currentPlayer = players.get(currentPlayerI);
        
       
        if (views.get(currentPlayerI) == playerView) {
          
            if (board.isCellEmpty(row, col)) {

                board.setCell(row, col, currentPlayer.getSymbol());

               
                for (View view : views) {
                    view.updateButton(row, col, currentPlayer.getSymbol());
                }

                if (ruleEngine.checkWin(board, currentPlayer.getSymbol())) {
                    System.out.println("Player " + currentPlayer.getSymbol() + " wins!");
                    for(View view : views) {
                    view.enableButtons(false);	
                    }
                    return;
                }

                switchPlayer();
            }
        }
    }

    private void switchPlayer() {
        currentPlayerI = (currentPlayerI + 1) % players.size(); 

       
        for (int i = 0; i < views.size(); i++) {
            views.get(i).enableButtons(i == currentPlayerI);  
        }
    }
}
