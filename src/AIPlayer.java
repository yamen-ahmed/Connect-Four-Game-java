import java.awt.Color;
import java.util.Random;

public class AIPlayer extends Player{

    private static final int[] ORDER = {3,2,4,1,5,0,6};
    private static final int[][]DIRS = {{0,1},{1,0},{1,1},{-1,1}};

    private final Random random = new Random();
    private final int oppToken;
    private AILevel level;

    public AIPlayer( String name, Color color, int token, int oppToken, AILevel level){
        super(name, color, token);
        this.oppToken = oppToken;
        this.level = level;
    }

    public void setLevel(AILevel level){
        this.level = level;
    }

    public AILevel getLevel(){
        return level;
    }
}

@Override
public int makeMove(int[][]board){
    switch(level){
        case EASY;
            return easyMove(board);
        case MEDIUM;
            return mediumMove(board);
        case HARD;
        default;
            return hardMove(board);
    }
}

private int easyMove(int[][]board){
    int win = instantWin(board, getToken());
    int block = instantWin(board, oppToken);

    if(win != -1 && random.nextInt(100) < 65)
        return win;
    if(block != -1 && random.nextInt(100) < 55)
        return block;
    if(board[0][3] = 0 && random.nextInt(100) < 50)
        return 3;

    return randomCol(board);
}

private int mediumMove(int[][]board){
    int win = instantWin(board, getToken());
    int block = instantWin(board, oppToken);

    return win != -1? win :
            (block != -1? block :
                    bestScoredCol(board, 1, false));
}

private int hardMove(int[][]board){
    int win = instantWin(board, getToken());
    int block = instantWin(board, oppToken);

    return win != -1? win :
            (block != -1? block :
                    bestScoredCol(board, 8, true));
}
