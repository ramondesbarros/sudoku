package sudoku;

import br.com.diodesafiocodigo.globant.sudoku.service.SudokuGenerator;
import br.com.diodesafiocodigo.globant.sudoku.ui.custom.screen.MainScreen;

import java.util.HashMap;
import java.util.Map;

public class UIMain {

    public static void main(String[] args) {
        Map<String, String> gameConfig;

        if (args == null || args.length == 0) {
            System.out.println("No game configuration provided via args. Generating a random puzzle with 10 revealed numbers.");
            gameConfig = SudokuGenerator.generatePuzzle(10);
        } else {
            gameConfig = new HashMap<>();
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    gameConfig.put(i + "," + j, "0,false");
                }
            }

            for (var arg : args) {
                if (arg == null || !arg.contains(";")) {
                    System.err.println("Invalid argument: '" + arg + "'. Expected format 'key;value' where key is 'row,col' and value is 'number,boolean'.");
                    return;
                }
                var parts = arg.split(";", 2);
                var key = parts[0];
                var value = parts[1];
                if (!key.contains(",") || !value.contains(",")) {
                    System.err.println("Invalid argument: '" + arg + "'. Expected key 'row,col' and value 'number,boolean'.");
                    return;
                }
                gameConfig.put(key, value);
            }
        }

        var mainScreen = new MainScreen(gameConfig);
        mainScreen.buildMainScreen();
    }
}
