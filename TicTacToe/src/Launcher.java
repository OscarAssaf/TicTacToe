public class Launcher {
    public static void main(String[] args) {
        int numPlayers = 2;  
        int boardRows = 5;
        int boardCols = 5;
        int winCondition = 3; 

        Controller controller = new Controller(numPlayers, boardRows, boardCols, winCondition);

       
        for (int i = 0; i < numPlayers; i++) {
            View view = new View(boardRows, boardCols, controller, i);  
            controller.addViewForPlayer(view);
        }
    }
}
