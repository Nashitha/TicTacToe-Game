
package com.projects;

import java.util.Scanner;

public class TicTacToeGame {

    static char[][] board = new char[3][3];
    static char player = 'X';
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = ' ';
            }
        }

        System.out.println("Start the game!");

        while (true) {

            printBoard();

            System.out.println(player + "'S turn");

            System.out.println("Enter row between (0-2)");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.next();
                continue;
            }

            int row = sc.nextInt();

            if (row < 0 || row > 2) {
                System.out.println("Invalid row! Enter between 0 and 2.");
                continue;
            }

            System.out.println("Enter column between (0-2)");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.next();
                continue;
            }

            int column = sc.nextInt();

            if (column < 0 || column > 2) {
                System.out.println("Invalid column! Enter between 0 and 2.");
                continue;
            }

            System.out.println("(" + row + "," + column + ")");

            if (board[row][column] != ' ') {
                System.out.println("Position already occupied!");
                continue;
            }

            board[row][column] = player;

            if (checkWinner()) {
                System.out.println(player + " is the winner!");
                printBoard();
                break;
            }

            if (isBoardFull()) {
                System.out.println("Board is full. Game over!");
                printBoard();
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    static void printBoard() {

        System.out.println("-------");

        for (int i = 0; i < board.length; i++) {

            System.out.print("|");

            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + "|");
            }

            System.out.println();
            System.out.println("-------");
        }
    }

    static boolean checkWinner() {

        for (int i = 0; i < board.length; i++) {

            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }
        }

        for (int i = 0; i < board.length; i++) {

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {
                return true;
            }
        }

        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }

    static boolean isBoardFull() {

        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board.length; j++) {

                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }
}


