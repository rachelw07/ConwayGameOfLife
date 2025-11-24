package GameOfLife;

public class Main {
    public static void main(String[] args) throws java.io.IOException {
        ConwaysGame currentGame = new ConwaysGame(6, "B3/S23", "toad.txt");
        currentGame.runGame();
        }
    }