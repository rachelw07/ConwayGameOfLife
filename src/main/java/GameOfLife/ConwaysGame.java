package GameOfLife;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class ConwaysGame {
    private GameBoard board;

    public ConwaysGame(int size, String rule, String inputFile) throws FileNotFoundException {
        ArrayList<Integer> surviveIf = new ArrayList<Integer>();
        ArrayList<Integer> bornIf = new ArrayList<Integer>();

        this.board = new GameBoard(size, rule);
        this.board.setBoardFromFile(inputFile);
    }


    public void printBoard(){
        this.board.printBoard();
    }

    public void runGeneration(){
        this.board.nextGeneration();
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
