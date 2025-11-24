package GameOfLife;

public class Main {
    public static void main(String[] args) throws java.io.IOException {
        ConwaysGame currentGame = new ConwaysGame(5, "B3/S23");

        currentGame.runGame();
        }
    }