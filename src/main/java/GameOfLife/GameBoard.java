package GameOfLife;

public class GameBoard {
    //cells are dead if 0 and alive if 1
    private int[][] boardArray;
    private int size;

    public GameBoard(int n){
        this.boardArray = new int[n][n];
        size = n;
    }

    public void printBoard(){
        for(int row = 0;row<this.size;row++){
            for(int col = 0;col<this.size;col++){
                System.out.print(this.boardArray[row][col]);
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    public int countLiveNeighbours(int col, int row) {
        int count = 0;
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                int testCol = col + i;
                int testRow = row + i;
                if ((testCol == col && testRow == row) || (testCol >= this.size) || (testCol < 0) || (testRow >= this.size) || (testRow<0)) {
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

    public void setCell(int col, int row, int value){
        this.boardArray[col][row] = value;
    }


}
