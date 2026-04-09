package sudoku.ui.custom.button;

import javax.swing.*;
import java.awt.event.ActionListener;

public class ButtonCheckGameStatusButton extends JButton {

    public ButtonCheckGameStatusButton(final ActionListener actionListener) {
        this.setText("Verificar jogo");
        this.addActionListener(actionListener);
    }
}
