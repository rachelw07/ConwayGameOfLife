package GameOfLife;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class GameBoard {
    //cells are dead if 0 and alive if 1
    private int[][] boardArray;
    private int size;
    private ArrayList<Integer> surviveIf;
    private ArrayList<Integer> bornIf;

    public GameBoard(int n, String rule){
        size = n;
        this.surviveIf = new ArrayList<Integer>();
        this.bornIf = new ArrayList<Integer>();
        this.readNotation(rule);
    }

    public void setBoardFromFile(String fileToRead) {
        this.boardArray = readGameBoard(fileToRead);
    }

    public void printBoard(){
        for(int col = 0;col<this.size;col++){
            for(int row = 0;row<this.size;row++){
                System.out.print(this.boardArray[col][row]);
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    public int countLiveNeighbours(int col, int row) {
        int count = 0;
        int testCol;
        int testRow;
        for (int i = -1; i < 2; i++) {
            testCol = col + i;
            if ((testCol >= this.size) || (testCol < 0)) {
                continue;
            }
            for (int j = -1; j < 2; j++) {
                testRow = row + j;
                if ((testCol == col && testRow == row) || (testRow >= this.size) || (testRow<0)) {
                    continue;
                }
                if (this.boardArray[testCol][testRow] == 1){
                    count += 1;
                }

            }
        }
        return count;
    }

    public boolean getCell(int col, int row){
        return this.boardArray[col][row] == 1;
    }

    public int[][] readGameBoard(String resourcePath) {
        int [][] newBoard = new int[this.size][this.size];

        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                System.out.println("Resource not found " + resourcePath);
                return newBoard;
            }
            try (Scanner fileReader = new Scanner(is)) {
                while (fileReader.hasNextLine()) {
                    for (int i = 0; i < newBoard.length; i++) {
                        String[] line = fileReader.nextLine().trim().split(" ");
                        for (int j = 0; j < line.length; j++) {
                            newBoard[i][j] = Integer.parseInt(line[j]);
                        }
                    }
                }
            }
        }
        catch (java.io.IOException e){
            System.out.println("An error occured reading resource: " + e.getMessage());
            }
        return newBoard;
    }

    public void nextGeneration(){
        int[][] newBoard = new int[this.size][this.size];
        int nextCell;
        for (int col=0;col<this.size;col++){
            for (int row=0;row<this.size;row++){
                nextCell = computeCell(col, row);
                newBoard[col][row] = nextCell;
            }
        }
        this.boardArray = newBoard;
    }

    public int computeCell(int col, int row){
        boolean isLive = this.getCell(col, row);
        int neighbours = this.countLiveNeighbours(col, row);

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

}
