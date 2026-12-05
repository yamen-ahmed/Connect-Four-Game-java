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
    private final JLabel statusLb1 = new JLabel("Select AI Power & Press 'START GAME'!" , SwingConstants.CENTER);

    public ConnectFourGame(String playerName){
        this.human = new HumanPlayer(playerName, new Color(255, 65, 108), 1);
        streakLbl.setText(getStreakText());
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
    public void onBoardClicked(int mouseX,int panelWidth){
        if(!active || !humanTurn || animating)
            return;
        handleHumanMove(mouseX / Math.max(1, panelWidth / board.getCols())
        );
    }
    private void setupUI(){
        setTitle("Connect Four - OOP JAVA EDITION BY YAMEN & NASAR");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(2, 1));

        top.setBackground(new Color(30, 39, 73));

        top.setBorder( BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel controls =new JPanel(new FlowLayout(FlowLayout.CENTER, 14 ,5));

        controls.setOpaque(false);

        styleBtn(startBtn, new Color(0, 200, 150), 14);

        startBtn.addActionListener(e -> startgame());

        JLabel aiLbl = new JLabel("AL POWER:");
        aiLbl.setFont(new Font("SansSerif", Font.BOLD, 14 ));

        aiLbl.setForeground(Color.WHITE);

        levelBox.setSelectedItem(AILevel.HARD);

        levelBox.setFont(new Font("SansSerif", Font.BOLD, 14)); // FONT


        levelBox.addActionListener(e -> {
            AILevel sel = (AILevel) levelBox,getSelectedItem();
            if (sel != null) {
                ai.setLevel(sel);
                streakLbl.setText(getStreakText());

                statusLbl.setText(
                        "AI Power set to " + sel +
                                ". Click Start/Restart!"
                );
            }
        });

        streakLbl.setFont(
                new Font("SansSerif", Font.BOLD, 14)
        );

        streakLbl.setForeground(
                new Color(130, 230, 255)
        );

        styleBtn(resetStreakBtn, new Color(235, 77, 75), 13);

        resetStreakBtn.addActionListener(
                e -> resetStreak()
        );

        controls.add(startBtn);
        controls.add(aiLbl);
        controls.add(levelBox);
        controls.add(streakLbl);
        controls.add(resetStreakBtn);

        statusLbl.setFont(
                new Font("SansSerif", Font.BOLD, 17)
        );

        statusLbl.setForeground(Color.WHITE);

        top.add(controls);
        top.add(statusLbl);

        add(top, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void styleBtn(JButton btn, Color bg, int size) {
        btn.setFont(
                new Font("SansSerif", Font.BOLD, size)
        );

        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }
        }











    }







}
