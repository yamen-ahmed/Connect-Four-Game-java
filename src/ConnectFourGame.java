import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

interface Playable{
    void startGame();
    void resetGame();
    boolean checkWin(int playerToken);
}

interface WinStreakTracker{
    void recordWin(boolean isHuman);   // counts streak
    void resetStreak();      // streak end
    String getStreakText();

}

enum AILevel {        // level of aI
    EASY, MEDIUM, HARD
}

public class ConnectFourGame extends JFrame implements Playable, WinStreakTracker  {
    private final GameBoard board = new GameBoard();
    private final HumanPlayer human;
    private final AIPlayer ai = new AIPlayer("Mahimsir-AI", new Color(255, 210, 0), 2, 1, AILevel.HARD); //AI NAME

    private final int[][] streaks = new int[AILevel.values().length][2];
    private boolean active = false;
    private boolean humanTurn = true;
    private boolean animating = false;

    private int animCol = -1;
    private int animY = 0;
    private int animTargetY = 0;
    private Color animColor;
    private Timer dropTimer;
    private final BoardPanel boardPanel = new BoardPanel(this);
    private final JButton startBtn = new JButton("START GAME"); //GAME SHURU. NAME CHANGE POSSIBLE

    private final JButton resetStreakBtn = new JButton("RESET STREAK"); //RESETS STREAK .
    private final JComboBox<AILevel> levelBox = new JComboBox<>(AILevel.values());
    private final JLavel statusLb1 = new JLabel("Select AI Power & Press 'START GAME'!" , SwingConstants.CENTER);

    public ConnectFourGame(String playerName){
        this.human = new HumanPlayer(playerName, new Color(255, 65, 108), 1);
        streakLb1.setText(getStreakText());
        setupUI();
    }
    public GameBoard getBoard(){
        return board;
    }
    public HumanPlayer getHuman(){
        return human;
    }
    public AIPlayer getAI(){
        return ai;
    }
    public boolean isAnimating (){
        return animating;
    }
    public int getAnimCol (){
        return animCol;
    }
    public int getAnimY (){
        return animY;
    }
    public Color getAnimColor(){
        return animColor;
    }






}
