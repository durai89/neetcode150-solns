package org.neetcode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

public class ValidSudoku {

    public boolean isValidSudokuBruteForce(char[][] board) {
        return isRowValid(board) && isColValid(board) && isGridValid(board);
    }

    public boolean isValidSudoku(char[][] board) {
        List<Set<Character>> rows = new ArrayList<>();
        List<Set<Character>> cols = new ArrayList<>();
        List<Set<Character>> grid = new ArrayList<>();

        for (int i=0; i < 9; i++) {
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            grid.add(new HashSet<>());
        }

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == '.') {
                    continue;
                }
                if (rows.get(row).contains(board[row][col])) {
                    return false;
                }
                if (cols.get(col).contains(board[row][col])) {
                    return false;
                }
                int gridKey = ((row / 3) * 3)  + (col / 3);
                if (grid.get(gridKey).contains(board[row][col])) {
                    return false;
                }

                rows.get(row).add(board[row][col]);
                cols.get(col).add(board[row][col]);
                grid.get(gridKey).add(board[row][col]);
            }
        }
        return true;
    }

    private boolean isRowValid(char[][] board) {
        for (char[] chars : board) {
            Set<Character> visited = new HashSet<>();
            for (char aChar : chars) {
                if (aChar != '.') {
                    if (visited.contains(aChar)) {
                        return false;
                    }
                    visited.add(aChar);
                }
            }
        }
        return true;
    }

    private boolean isColValid(char[][] board) {
        for (int j=0; j < board.length; j++) {
            Set<Character> visited = new HashSet<>();
            for (int i=0; i < board[j].length; i++) {
                if (board[i][j] != '.') {
                    if (visited.contains(board[i][j])) {
                        return false;
                    }
                    visited.add(board[i][j]);
                }
            }
        }
        return true;
    }

    private boolean isGridValid(char[][] board) {
        for (int grid = 0; grid < board.length; grid++) {
            Set<Character> visited = new HashSet<>();
            for (int row=0; row < 3; row++) {
                int cRow = (grid / 3) * 3 + row;
                for (int col=0; col < 3; col++) {
                    int cCol = (grid % 3) * 3 + col;
                    if (board[cRow][cCol] != '.') {
                        if (visited.contains(board[cRow][cCol])) {
                            return false;
                        }
                        visited.add(board[cRow][cCol]);
                    }
                }
            }
        }
        return true;
    }

    private static char[][] toBoard(String... rows) {
        char[][] board = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            board[i] = rows[i].toCharArray();
        }
        return board;
    }

    private static void check(String name, char[][] board, boolean expected) {
        boolean actual = new ValidSudoku().isValidSudoku(board);
        System.out.println((actual == expected ? "PASS" : "FAIL") + " " + name
                + " -> expected " + expected + ", got " + actual);
    }

    public static void main(String[] args) {
        // Example 1: valid board
        check("example 1", toBoard(
                "12..3....",
                "4..5.....",
                ".98.....3",
                "5...6...4",
                "...8.3..5",
                "7...2...6",
                "......2..",
                "...419..8",
                "....8..79"), true);

        // Example 2: duplicate '1' in the top-left 3x3 box
        check("example 2 (duplicate in box)", toBoard(
                "12..3....",
                "4..5.....",
                ".91.....3",
                "5...6...4",
                "...8.3..5",
                "7...2...6",
                "......2..",
                "...419..8",
                "....8..79"), false);

        // Duplicate '5' in the first row
        check("duplicate in row", toBoard(
                "5...5....",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                "........."), false);

        // Duplicate '7' in the last column
        check("duplicate in column", toBoard(
                "........7",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                "........7"), false);

        // Duplicate '9' in the bottom-right box (rows and columns differ)
        check("duplicate in bottom-right box", toBoard(
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                "......9..",
                ".........",
                "........9"), false);

        // Empty board is valid
        check("empty board", toBoard(
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                ".........",
                "........."), true);
    }
}
