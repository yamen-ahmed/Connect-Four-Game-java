import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class BoardPanel extends JPanel{
    private final ConnectFourGame game;

    public BoardPanel(ConnectFourGame game){
        this.game = game;
        addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                game.onBoardClicked(e.getX(), getWidth());
            }
        });
    }
    private void drawPiece(Graphics2D g2, int x, int y, int d , Color color){
        g2.setColor(color);
        g2.fillOval(x, y, d, d);
        g2.setColor(new Color(255,255,255,90));
        g2.setStroke(new BasicStroke(3));
        g2.drawOval(x + 4, y + 4, d - 8, d - 8);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setPaint(new GradientPaint(0, 0, new Color(72, 52, 212), getWidth(), getHeight(), new Color(25, 130, 196)));
        g2.fillRect(0, 0, getWidth(), getHeight());


        GameBoard board = game.getBoard();
        int rows = board.getRows(), cols = board.getCols();

        int cellW = getWidth() / cols;
        int cellH = getHeight() / rows;
        int diam = Math.min(cellW, cellH) - 16;

        int[][] grid = board.getGrid();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++) {
                int x = c * cellW + (cellW - diam) / 2;
                int y = r * cellH + (cellH - diam) / 2;
                switch (grid[r][c]) {
                    case 1:
                        drawPiece(g2, x, y, diam, game.getHuman().getPieceColor());
                        break;

                    case 2:

                        drawPiece(g2, x, y, diam, game.getAI().getPieceColor());
                        break;

                    default:
                        g2.setColor(new Color(235, 242, 250));
                        g2.fillOval(x, y, diam, diam);
                        break;

                }

            }
        if (game.isAnimating() && game.getAnimCol() >= 0 && game.getAnimColor() != null) {
            drawPiece(g2, game.getAnimCol() * cellW + (cellW - diam) / 2,
                    game.getAnimY(), diam, game.getAnimColor());
        }
    }
}
