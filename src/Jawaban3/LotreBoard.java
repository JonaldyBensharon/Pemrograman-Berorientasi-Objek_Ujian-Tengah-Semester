package Jawaban3;

import java.util.Random;
import static java.lang.System.out;

public class LotreBoard {
    private char[][] board;
    private boolean[][] revealed;
    private int data[][];

    private int baris = 4;
    private int kolom = 5;
    private int kotakAman = 0;
    private boolean gameOver = false;

    public LotreBoard() {
        this.board = new char[baris][kolom];
        this.revealed = new boolean[baris][kolom];
        this.data = new int[baris][kolom];

        generateBoard();
    }

    public void generateBoard() {
        Random random = new Random();

        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                this.data[i][j] = 0;
                this.revealed[i][j] = false;
                this.board[i][j] = '*';
            }
        }

        int jumlahBom = 0;
        while(jumlahBom < 2) {
            int bomBaris = random.nextInt(baris);
            int bomKolom = random.nextInt(kolom);

            if(this.data[bomBaris][bomKolom] == 0) {
                this.data[bomBaris][bomKolom] = 1;
                jumlahBom++;
            }
        }
    }

    public void displayBoard() {
        out.println("\n* * * * * Papan Lotre * * * * *\n");
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                if(!this.revealed[i][j]) {
                    out.print("*   ");
                } else {
                    if(this.data[i][j] == 0) {
                        out.print("O   ");
                    } else {
                        out.print("X   ");
                    }
                }
            }
            out.println();
        }
        out.println();
    }

    public int guess(int row, int col) {
        if(revealed[row][col]) {
            out.println("Kotak ini sudah dibuka sebelumnya. Silakan pilih kotak lain!");
            return 0;
        }

        this.revealed[row][col] = true;

        if(this.data[row][col] == 0) {
            this.board[row][col] = 'O';
            this.kotakAman++;
            return 1;
        } else {
            this.board[row][col] = 'X';
            this.gameOver = true;
            return 2;
        }
    }

    public boolean isGameOver() {
        if(this.gameOver) {
            return true;
        }

        if(this.kotakAman == 18) {
            this.gameOver = true;
            return true;
        }

        return false;
    }

    public boolean isWin() {
        if(this.kotakAman == 18) {
            return true;
        }

        return false;
    }
}
