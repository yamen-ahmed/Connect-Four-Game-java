import java.awt.Color;

public abstract class Player {
    private final String name;
    private final Color pieceColor;
    private final int token;

    public Player(String name, Color pieceColor, int token){
        this.name = name;
        this.pieceColor = pieceColor;
        this.token = token;
    }

    public String getName() {
        return name;
    }
    public Color getPieceColor(){
        return pieceColor;
    }
    public int getToken(){
        return token;
    }
    public abstract int makeMove(int[][] board);
}