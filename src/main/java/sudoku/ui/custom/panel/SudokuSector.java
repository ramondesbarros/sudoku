package sudoku.ui.custom.panel;

import br.com.diodesafiocodigo.globant.sudoku.ui.custom.input.NumberText;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;
import java.util.Objects;

import static java.awt.Color.black;

public class SudokuSector extends JPanel {

    public SudokuSector (final List<NumberText> textFields) {
        Objects.requireNonNull(textFields, "textFields must not be null");
        var dimension = new Dimension(170, 170);
        this.setLayout(new GridLayout(3, 3));
        this.setPreferredSize(dimension);
        this.setBorder(new LineBorder(black, 2, true));
        this.setVisible(true);
        textFields.forEach(this::add);
    }
}
