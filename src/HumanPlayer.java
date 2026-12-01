import java.awt.Color;

public class HumanPlayer extends Player {
    private int selectedColumn = -1;

    public HumanPlayer(String name, Color pieceColor, int token){
        super(name, pieceColor, token);
    }

    public void setSelectedColumn(int col){
        this.selectedColumn = col;
    }

    @Override
    public int makeMove(int[][] board){
        return selectedColumn;
    }
}