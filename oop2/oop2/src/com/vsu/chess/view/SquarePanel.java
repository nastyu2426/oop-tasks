package com.vsu.chess.view;

import com.vsu.chess.model.IMovable;
import javax.swing.*;
import java.awt.*;

public class SquarePanel extends JPanel {
    private final int row, col;
    private final boolean isLight;
    private IMovable piece;
    private boolean highlighted = false;
    private boolean inCheck = false;

    private static final Color LIGHT = new Color(240, 217, 181);
    private static final Color DARK  = new Color(181, 136, 99);
    private static final Color HIGHLIGHT = new Color(144, 238, 144);
    private static final Color CHECK_COLOR = new Color(255, 80, 80);

    public SquarePanel(int row, int col, boolean isLight) {
        this.row = row;
        this.col = col;
        this.isLight = isLight;
        setPreferredSize(new Dimension(70, 70));
    }

    public void setPiece(IMovable piece) { this.piece = piece; repaint(); }
    public void setHighlighted(boolean h) { this.highlighted = h; repaint(); }
    public void setInCheck(boolean c) { this.inCheck = c; repaint(); }
    public int getRow() { return row; }
    public int getCol() { return col; }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(isLight ? LIGHT : DARK);
        g2.fillRect(0, 0, getWidth(), getHeight());

        if (inCheck) {
            g2.setColor(CHECK_COLOR);
            g2.fillOval(5, 5, getWidth()-10, getHeight()-10);
        }
        if (highlighted) {
            if (piece != null) {
                g2.setColor(new Color(255, 80, 80));
                g2.setStroke(new BasicStroke(4));
                g2.drawOval(8, 8, getWidth()-16, getHeight()-16);
            } else {
                g2.setColor(HIGHLIGHT);
                g2.fillOval(getWidth()/2-12, getHeight()/2-12, 24, 24);
            }
        }

        if (piece != null) {
            g2.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 52));
            g2.setColor(Color.BLACK);
            String s = String.valueOf(piece.getUnicodeSymbol());
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(s)) / 2;
            int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(s, x, y);
        }
    }
}