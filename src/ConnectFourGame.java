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
    private final JLabel statusLbl = new JLabel("Select Difficulty Level & Press 'START GAME'!" , SwingConstants.CENTER);
    private final JLabel streakLbl = new JLabel("", SwingConstants.LEFT);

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

        startBtn.addActionListener(e -> startGame());

        JLabel aiLbl = new JLabel("Difficulty Level:");
        aiLbl.setFont(new Font("SansSerif", Font.BOLD, 14 ));

        aiLbl.setForeground(Color.WHITE);

        levelBox.setSelectedItem(AILevel.HARD);

        levelBox.setFont(new Font("SansSerif", Font.BOLD, 14)); // FONT


        levelBox.addActionListener(e -> {
            AILevel sel = (AILevel) levelBox.getSelectedItem();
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
    @Override
    public void startGame() {
        if (dropTimer != null && dropTimer.isRunning())
            dropTimer.stop();

        animating = false;
        animCol = -1;

        board.clearBoard();

        active = true;
        humanTurn = true;

        startBtn.setText("RESTART GAME");

        statusLbl.setText(
                human.getName() + "'s Turn vs " +
                        ai.getLevel() + " AI"
        );

        boardPanel.repaint();
    }

    @Override
    public void resetGame() {
        startGame();
    }

    @Override
    public boolean checkWin(int token) {
        return BoardRules.hasFour(board.getGrid(), token);
    }

    @Override
    public void recordWin(boolean isHuman) {
        int idx = ai.getLevel().ordinal();

        if (isHuman) {
            streaks[idx][0]++;
            streaks[idx][1] = 0;
        } else {
            streaks[idx][1]++;
            streaks[idx][0] = 0;
        }

        streakLbl.setText(getStreakText());
    }

    @Override
    public void resetStreak() {
        int idx = ai.getLevel().ordinal();

        streaks[idx][0] = 0;
        streaks[idx][1] = 0;

        streakLbl.setText(getStreakText());
    }

    @Override
    public String getStreakText() {
        int idx = ai.getLevel().ordinal();

        return ai.getLevel() + " Streak | " +
                human.getName() + ": " + streaks[idx][0] +
                "  |  AI: " + streaks[idx][1];
    }

    private void animateDrop(
            int col, int targetRow, Player player, Runnable onDone
    ) {
        int cellW = boardPanel.getWidth() / board.getCols();
        int cellH = boardPanel.getHeight() / board.getRows();

        int diam = Math.min(cellW, cellH) - 16;
        int step = Math.max(18, cellH / 4);

        animating = true;
        animCol = col;

        animY = (cellH - diam) / 2;

        animTargetY =
                targetRow * cellH + (cellH - diam) / 2;

        animColor = player.getPieceColor();

        dropTimer = new Timer(16, e -> {
            if (animY + step < animTargetY) {
                animY += step;
                boardPanel.repaint();
            } else {
                animY = animTargetY;

                dropTimer.stop();

                animating = false;
                animCol = -1;

                board.setCell(
                        targetRow, col, player.getToken()
                );


                boardPanel.repaint();

                onDone.run();
            }
        });

        dropTimer.start();
    }

    private void handleHumanMove(int col) {
        if (!active || !humanTurn || animating)
            return;

        human.setSelectedColumn(col);

        int chosenCol =
                human.makeMove(board.getGrid());

        int row = board.findAvailableRow(chosenCol);

        if (row == -1)
            return;

        animateDrop(chosenCol, row, human, () -> {

            if (checkWin(human.getToken())) {
                active = false;
                recordWin(true);

                statusLbl.setText(
                        "🎉  " + human.getName() +
                                " WINS! Press Restart to play again."
                );

            } else if (board.isFull()) {
                active = false;

                statusLbl.setText(
                        "It's a DRAW! Board is full."
                );

            } else {
                humanTurn = false;

                statusLbl.setText(
                        "AI (" + ai.getLevel() +
                                ") is calculating move..."
                );

                Timer t = new Timer(
                        300, e -> performAIMove()
                );

                t.setRepeats(false);
                t.start();
            }
        });
    }

    private void performAIMove() {
        if (!active || animating)
            return;

        int col = ai.makeMove(board.getGrid());

        int row = board.findAvailableRow(col);

        if (row == -1)
            return;

        animateDrop(col, row, ai, () -> {

            if (checkWin(ai.getToken())) {
                active = false;
                recordWin(false);

                statusLbl.setText(
                        "🤖 ShingHoPurush AI (" + ai.getLevel() +
                                ") WINS! Press Restart to try again."
                );

            } else if (board.isFull()) {
                active = false;

                statusLbl.setText(
                        "It's a DRAW! Board is full."
                );

            } else {
                humanTurn = true;

                statusLbl.setText(
                        human.getName() + "'s Turn"
                );
            }
        });
    }

    private static String parseNameWithScanner(String raw) {
        if (raw == null || raw.trim().isEmpty())
            return "Player 1";

        try (Scanner sc = new Scanner(raw.trim())) {
            return sc.hasNextLine()
                    ? sc.nextLine().trim()
                    : "Player 1";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            String input = JOptionPane.showInputDialog(
                    null,
                    "Enter your Player Name:",
                    "Connect Four - GUI Setup",
                    JOptionPane.PLAIN_MESSAGE
            );
            new ConnectFourGame(
                    parseNameWithScanner(input));
        });
    }
}
