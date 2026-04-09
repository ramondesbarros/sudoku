package sudoku.ui.custom.button;

import javax.swing.*;
import java.awt.event.ActionListener;

public class GenerateNewGame extends JButton {

    public GenerateNewGame(final ActionListener actionListener) {
        this.setText("Gerar Novo Jogo");
        this.addActionListener(actionListener);
    }
}
