package sudoku.service;

import br.com.diodesafiocodigo.globant.sudoku.model.Board;
import br.com.diodesafiocodigo.globant.sudoku.model.GameStatusEnum;
import br.com.diodesafiocodigo.globant.sudoku.model.Space;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class BoardService {

    private final static int BOARD_LIMIT = 9;

    private final Board board;

    public BoardService(final Map<String, String> gameConfig) {
        this.board = new Board(initBoard(gameConfig));
    }

    public List<List<Space>> getSpaces() {
        return this.board.getSpaces();
    }

    public void reset() {
        this.board.reset();
    }

    public boolean hasErros() {
        return this.board.hasErrors();
    }

    public GameStatusEnum getStatus () {
        return board.getStatus();
    }

    public boolean gameIsFinished() {
        return board.gameIsFinished();
    }

    private List<List<Space>> initBoard(final Map<String, String> gameConfig) {
        Objects.requireNonNull(gameConfig, "gameConfig must not be null");
        List<List<Space>> spaces = new ArrayList<>();
        for (int i = 0; i < BOARD_LIMIT; i++) {
            spaces.add(new ArrayList<>());
            for (int j = 0; j < BOARD_LIMIT; j++) {
                String key = "%s,%s".formatted(i, j);
                var positionConfig = gameConfig.get(key);
                if (positionConfig == null) {
                    throw new IllegalArgumentException("Missing gameConfig for position " + key + ". Provided keys: " + gameConfig.keySet());
                }
                var parts = positionConfig.split(",");
                if (parts.length < 2) {
                    throw new IllegalArgumentException("Invalid config for position " + key + ": '" + positionConfig + "'. Expected format 'number,boolean'");
                }
                int expected;
                try {
                    expected = Integer.parseInt(parts[0]);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Invalid integer for position " + key + ": '" + parts[0] + "'", ex);
                }
                var fixed = Boolean.parseBoolean(parts[1]);
                var currentSpace = new Space(expected, fixed);
                spaces.get(i).add(currentSpace);
            }
        }

        return spaces;
    }
}
