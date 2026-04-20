package Jawaban3;

import java.util.Scanner;
import static java.lang.System.out;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard lotre = new LotreBoard();

        out.println("\n* * * * * * * Permainan Lotre Gosok Elektronik * * * * * * *");
        while(!lotre.isGameOver()) {
            lotre.displayBoard();

            int baris, kolom;
            while(true) {
                try{
                    out.print("Masukkan baris dari kotak tebakan Anda (0-3): ");
                    baris = Integer.parseInt(scanner.nextLine());

                    if(baris < 0 || baris > 3) {
                        out.println("Input baris harus berupa angka dari 0 sampai 3.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    out.println("Input harus berupa angka dari 0 sampai 3.");
                }
            }

            while(true) {
                try{
                    out.print("Masukkan kolom dari kotak tebakan Anda (0-4): ");
                    kolom = Integer.parseInt(scanner.nextLine());

                    if(kolom < 0 || kolom > 4) {
                        out.println("Input kolom harus berupa angka dari 0 sampai 4.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    out.println("Input harus berupa angka dari 0 sampai 4.");
                }
            }

            int tebakan = lotre.guess(baris, kolom);
            if(tebakan == 0) {
                continue;
            } else if(tebakan == 1) {
                out.println("Kotak [" + baris + "][" + kolom + "] aman! Silakan lakukan penebakan selanjutnya.");
            } else {
                out.println("Maaf, Anda menemukan BOM. Permainan berakhir!");
                lotre.displayBoard();
                break;
            }

            if(lotre.isWin()) {
                out.println("Anda membuka 18 kotak tanpa menemukan BOM. Selamat Anda menang!");
                lotre.displayBoard();
            }
        }
    }
}
