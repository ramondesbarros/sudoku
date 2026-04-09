package sudoku.ui.custom.screen;

import br.com.diodesafiocodigo.globant.sudoku.model.Space;
import br.com.diodesafiocodigo.globant.sudoku.service.BoardService;
import br.com.diodesafiocodigo.globant.sudoku.service.EventEnum;
import br.com.diodesafiocodigo.globant.sudoku.service.NotifierService;
import br.com.diodesafiocodigo.globant.sudoku.service.SudokuGenerator;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.button.ButtonCheckGameStatusButton;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.button.FinishGameButton;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.button.GenerateNewGame;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.button.ResetButton;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.frame.MainFrame;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.input.NumberText;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.panel.MainPanel;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.panel.SudokuSector;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MainScreen {

    private final static Dimension dimension = new Dimension(600, 600);

    // make boardService reassignable so we can generate a new game
    private BoardService boardService;
    private final NotifierService notifierService;

    private JButton finishGameButton;
    private JButton checkGameStatusButton;
    private JButton resetButton;
    private JButton generateNewGameButton;

    // keep references to frame/panel so we can rebuild content when generating new game
    private JFrame mainFrame;
    private JPanel mainPanel;

    public MainScreen(final Map<String, String> gameConfig) {
        this.boardService = new BoardService(gameConfig);
        this.notifierService = new NotifierService();
    }

    public void buildMainScreen() {
        this.mainPanel = new MainPanel(dimension);
        this.mainFrame = new MainFrame(dimension, mainPanel);
        buildBoardIntoPanel();
        addResetButton(mainPanel);
        addCheckGameStatusButton(mainPanel);
        addFinishGameButton(mainPanel);
        addGenerateNewGameButton(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void buildBoardIntoPanel() {
        mainPanel.removeAll();
        for (int r = 0; r < 9; r+=3) {
            var endRow = r + 2;
            for (int c = 0; c < 9; c+=3) {
                var endCol = c + 2;
                var spaces = getSpacesFromSector(boardService.getSpaces(), c, endCol, r, endRow);
                JPanel sector = generateSection(spaces);
                mainPanel.add(sector);
            }
        }
    }

    public void rebuildBoardWithNewConfig(final Map<String, String> newConfig) {
        this.boardService = new BoardService(newConfig);
        buildBoardIntoPanel();
        addResetButton(mainPanel);
        addCheckGameStatusButton(mainPanel);
        addFinishGameButton(mainPanel);
        addGenerateNewGameButton(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    public void buildMainScreenForTesting() {
        buildMainScreen();
    }

    private List<Space> getSpacesFromSector(List<List<Space>> spaces, final int initCol, final int endCol, final int initRow, final int endRow) {
        List<Space> spaceSector = new ArrayList<>();
        for (int r = initRow; r <= endRow; r++) {
            for (int c = initCol; c <= endCol; c++) {
                spaceSector.add(spaces.get(c).get(r));
            }
        }
        return spaceSector;
    }

    private JPanel generateSection(final List<Space> spaces) {
        List<NumberText> fields = new ArrayList<>(spaces.stream().map(NumberText::new).toList());
        fields.forEach(t -> notifierService.subscribe(EventEnum.CLEAR_SPACE, t));
        return new SudokuSector(fields);
    }

    private void addResetButton(JPanel mainPanel) {
        resetButton = new ResetButton(e -> {
            var dialogueResult = JOptionPane.showConfirmDialog(
                    null,
                    "Deseja realmente reiniciar o jogo?",
                    "Limpar o jogo",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (dialogueResult == 0) {
                boardService.reset();
                notifierService.notify(EventEnum.CLEAR_SPACE);
            }
        });
        mainPanel.add(resetButton);

    }

    private void addCheckGameStatusButton(JPanel mainPanel) {
        checkGameStatusButton = new ButtonCheckGameStatusButton(e -> {
            var hasErrors = boardService.hasErros();
            var gameStatus = boardService.getStatus();
            var message = switch (gameStatus){
                case NON_STARTED -> "O jogo não foi iniciado";
                case INCOMPLETE -> "O jogo está imcompleto";
                case COMPLETE -> "O jogo está completo";
            };
            message += hasErrors ? " e contém erros" : " e não contém erros";
            JOptionPane.showMessageDialog(null, message);
        });
        mainPanel.add(MainScreen.this.checkGameStatusButton);

    }

    private void addFinishGameButton(JPanel mainPanel) {
        finishGameButton = new FinishGameButton(e -> {
            if (boardService.gameIsFinished()){
                JOptionPane.showMessageDialog(null, "Parabéns você concluiu o jogo");
                resetButton.setEnabled(false);
                checkGameStatusButton.setEnabled(false);
                finishGameButton.setEnabled(false);
            } else {
                var message = "Seu jogo tem alguma inconsistência, ajuste e tente novamente";
                JOptionPane.showMessageDialog(null, message);
            }
        });
        mainPanel.add(finishGameButton);
    }

    private void addGenerateNewGameButton(JPanel mainPanel) {
        generateNewGameButton = new GenerateNewGame(e -> {
            var newConfig = SudokuGenerator.generatePuzzle(10);
            rebuildBoardWithNewConfig(newConfig);
        });
        mainPanel.add(generateNewGameButton);
    }
}
