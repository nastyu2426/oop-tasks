import com.vsu.chess.controller.ChessController;
import com.vsu.chess.model.ChessGame;
import com.vsu.chess.view.ChessBoardView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            ChessGame game = new ChessGame();
            ChessController controller = new ChessController(game);
            ChessBoardView view = new ChessBoardView(game, controller);
            controller.setView(view);
            view.setVisible(true);
        });
    }
}
