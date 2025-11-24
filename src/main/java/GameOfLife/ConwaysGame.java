package GameOfLife;
import java.util.ArrayList;

public class ConwaysGame {
    private ArrayList<Integer> surviveIf;
    private ArrayList<Integer> bornIf;
    private int gameSize;
    private GameBoard board;

    public ConwaysGame(int size, String rule){
        this.surviveIf = new ArrayList<Integer>();
        this.bornIf = new ArrayList<Integer>();
        this.gameSize = size;
        this.board = new GameBoard(size);
        this.readNotation(rule);
    }

    public void readNotation(String input){
        String sbFlag = "B";
        char[] inputArray = input.toCharArray();
        for (int i=0;i<inputArray.length;i++){
            if (inputArray[i] == 'B'){
                sbFlag = "B";
            } else if (inputArray[i] == 'S'){
                sbFlag = "S";
            } else if (inputArray[i] == '/'){

            } else{
                int value = Character.getNumericValue(inputArray[i]);
                if (sbFlag.equals("B")){
                    this.bornIf.add(value);
                } else {
                    this.surviveIf.add(value);
                }
            }
        }
    }

    public void printBoard(){
        this.board.printBoard();
    }

    public GameBoard nextGeneration(){
        GameBoard newBoard = new GameBoard(this.gameSize);
        for (int col=0;col<this.gameSize;col++){
            for (int row=0;row<this.gameSize;row++){
                int nextCell = computeCell(col, row);
                this.board.setCell(col, row, nextCell);
            }
        }
        return newBoard;
    }

    public void runGeneration(){
        this.board = nextGeneration();
    }

    public int computeCell(int col, int row){
        boolean isLive = this.board.getCell(col, row);
        int neighbours = this.board.countLiveNeighbours(col, row);

        if (isLive){
            if (this.surviveIf.contains(neighbours)) {
                return 1;
            } else{
                return 0;
            }
        }
        else{
            if (this.bornIf.contains(neighbours)){
                return 1;
            } else {
                return 0;
            }
        }
    }

    public void runGame() throws java.io.IOException {
        int userResponse = 0;
        while (userResponse != 'q') {
            this.printBoard();
            userResponse = System.in.read();
            this.runGeneration();

        }
    }


}
