import java.awt.Color;
import java.util.Random;

public class AIPlayer extends Player{

    private static final int[] ORDER = {3,2,4,1,5,0,6};
    private static final int[][] DIRS = {{0,1},{1,0},{1,1},{-1,1}
    };

    private final Random random = new Random();
    private final int oppToken;
    private AILevel level;

    public AIPlayer(String name, Color color, int token, int oppToken, AILevel level){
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


@Override
public int makeMove(int[][]board){
    switch(level){
        case EASY:
            return easyMove(board);
        case MEDIUM:
            return mediumMove(board);
        case HARD:
        default:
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
    if(board[0][3] == 0 && random.nextInt(100) < 50)
        return 3;

    return randomCol(board);
}

private int mediumMove(int[][]board){
    int win = instantWin(board, getToken());
    int block = instantWin(board, oppToken);

    return win != -1 ? win :
            (block != -1 ? block :
                    bestScoredCol(board, 1, false));
}

private int hardMove(int[][]board){
    int win = instantWin(board, getToken());
    int block = instantWin(board, oppToken);

    return win != -1? win :
            (block != -1? block :
                    bestScoredCol(board, 8, true));
}

private int bestScoredCol(int[][] board, int depth, boolean useMinimax){
    int bestCol = -1;
    int bestScore = Integer.MIN_VALUE;

    for(int col : ORDER){
        int row = openRow(board, col);
        if(row == -1)
            continue;

        board[row][col] = getToken();

        int score = useMinimax
                ? minimax(board, depth-1,
                Integer.MIN_VALUE / 2, Integer.MAX_VALUE / 2,
                false)
                :evalBoard(board);

        board[row][col] = 0;

        if(score > bestScore){
            bestScore = score;
            bestCol = col;
        }
    }

    return bestCol != -1? bestCol:
            randomCol(board);
}

private int minimax(int[][] board, int depth, int alpha, int beta, boolean maxAI){
    if(BoardRules.hasFour(board, getToken()))
        return  100_000 + depth * 1000;

    if(BoardRules.hasFour(board, oppToken))
        return - 100_000 - depth * 1000;

    if(BoardRules.isFull(board) || depth == 0)
        return evalBoard(board);

    int best = maxAI ? Integer.MIN_VALUE / 2 :
            Integer.MAX_VALUE / 2;

    for(int col : ORDER){
        int row = openRow(board, col);
        if(row == -1)
            continue;

        board[row][col] = maxAI ? getToken() :
                oppToken;

        int val = minimax(board, depth - 1, alpha,
                beta, !maxAI);
        board[row][col] = 0;

        if(maxAI) {
            best = Math.max(best, val);
            alpha = Math.max(alpha, best);
        }
        else{
            best = Math.min(best, val);
            beta = Math.min(beta, best);
        }

        if(alpha >= beta)
            break;
    }

    return best;
}

private int instantWin(int[][] board, int tok){
    for (int col: ORDER){
        int row = openRow(board, col);
        if (row == -1)
            continue;

        board[row][col] = tok;
        boolean won = BoardRules.hasFour(board,
                tok);
        board[row][col] = 0;

        if(won)
            return col;
    }

    return -1;
}

private int evalBoard(int[][] board){
    int rows = board.length;
    int cols = board[0].length;
    int score = 0;

    for (int r = 0; r < rows; r++){
        if (board[r][cols / 2] == getToken()) score += 18;
    }

    for(int[] d : DIRS){
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){

                int r3 = r + 3 * d[0];
                int c3 = c + 3 * d[1];

                if(r3 >= 0 && r3 < rows && c3 >= 0 && c3 < cols){
                    score += scoreWindow(
                            board[r][c],
                            board[r + d[0]][c + d[1]],
                            board[r + 2*d[0]][c + 2*d[1]],
                            board[r3][c3]
                    );
                }
            }
        }
    }

    return score;
}

private int scoreWindow(int a, int b, int c, int d){
    int ai = 0;
    int opp = 0;
    int empty = 0;

    for (int v : new int[]{a, b, c, d}){
        if (v == getToken())
            ai++;
        else if(v == oppToken)
            opp++;
        else
            empty++;
    }

    if (ai == 4)
        return 10_000;
    if(opp == 4)
        return -10_000;

    int s = (ai == 3 && empty == 1)
            ? 120
            : ((ai == 2 && empty == 2) ? 25 : 0);

    if (opp == 3 && empty == 1) s -= 180;
    else if (opp == 2 && empty == 2) s -= 35;

    return s;
}

private int openRow(int[][] board, int col){
    if (col < 0 || col >= board[0].length || board[0][col] != 0){
    return -1;
    }

    for(int r = board.length - 1; r >= 0; r--){
        if (board[r][col] == 0)
            return r;
    }

    return -1;
}

private int randomCol(int[][] board) {
    for (int i = 0; i < 60; i++) {
        int c = random.nextInt(board[0].length);
        if (board[0][c] == 0)
            return c;
    }

    for (int c = 0; c < board[0].length; c++) {
        if (board[0][c] == 0)
            return c;
    }

    return 0;
   }
}
