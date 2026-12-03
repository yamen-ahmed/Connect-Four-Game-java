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