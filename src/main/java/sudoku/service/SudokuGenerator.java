package sudoku.service;

import java.util.*;

public final class SudokuGenerator {

    private static final int SIZE = 9;
    private SudokuGenerator() {}

    public static int[][] generateSolution() {
        int[][] board = new int[SIZE][SIZE];
        fillBoard(board, 0);
        return board;
    }

    private static boolean fillBoard(int[][] board, int pos) {
        if (pos >= SIZE * SIZE) return true;
        int row = pos / SIZE;
        int col = pos % SIZE;

        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++) nums.add(i);
        Collections.shuffle(nums);

        for (int n : nums) {
            if (isValid(board, row, col, n)) {
                board[row][col] = n;
                if (fillBoard(board, pos + 1)) {
                    return true;
                }
                board[row][col] = 0;
            }
        }
        return false;
    }

    private static boolean isValid(int[][] board, int row, int col, int n) {
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == n) return false;
            if (board[i][col] == n) return false;
        }
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;
        for (int r = boxRow; r < boxRow + 3; r++) {
            for (int c = boxCol; c < boxCol + 3; c++) {
                if (board[r][c] == n) return false;
            }
        }
        return true;
    }

    public static Map<String, String> generatePuzzle(int revealedCount) {
        int[][] solution = generateSolution();
        Map<String, String> result = new HashMap<>();
        List<String> allKeys = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                allKeys.add(i + "," + j);
            }
        }
        Collections.shuffle(allKeys);
        Set<String> revealed = new HashSet<>(allKeys.subList(0, Math.max(0, Math.min(revealedCount, allKeys.size()))));

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                String key = i + "," + j;
                int expected = solution[i][j];
                boolean fixed = revealed.contains(key);
                result.put(key, expected + "," + fixed);
            }
        }
        return result;
    }
}

