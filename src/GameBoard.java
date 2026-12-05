public class GameBoard{

    private final int rows, cols;
    private final int[][] grid;

    public GameBoard(){
        this(6,7);
    }

    public GameBoard(int rows , int cols){
        this.rows = rows;
        this.cols = cols;
        this.grid = new int[rows][cols];
    }

    public int[][] getGrid(){
        return grid;
    }

    public int getRows(){
        return rows;
    }
    public int getCols(){
        return cols;
    }

    public void clearBoard(){
        for(int r = 0 ; r < rows ; r++){
            for(int c = 0 ; c < cols ; c++){
                grid[r][c]=0;
            }
        }
    }

    public int findAvailableRow(int col){
        if(col < 0 || col >= cols || grid[0][col] != 0){
            return -1;
        }

        for(int r= rows - 1; r >= 0 ; r--){
            if(grid[r][col] == 0) {
                return r;
            }
        }

        return -1;
    }

    public void setCell(int row, int col, int token){
        if(row >= 0 && row < rows && col>= 0 && col < cols){
            grid[row][col] = token;
        }
    }

    public int dropPiece(int col, Player player){
        return dropPiece(col, player.getToken());
    }
    public int dropPiece(int col, int token){
        int row = findAvailableRow(col);

        if(row != -1){
            grid[row][col] = token;
        }

        return row;
    }

    public boolean isFull(){
        return BoardRules.isFull(grid);
    }

}