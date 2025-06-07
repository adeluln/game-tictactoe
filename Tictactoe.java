
package tictactoe;
import java.util.Scanner;

public class Tictactoe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Scanner untuk input user
        
        // Menampilkan menu pilihan mode permainan
        System.out.println("=== TIC TAC TOE (0-2) ===");
        System.out.println("Pilih mode permainan:");
        System.out.println("1. Player vs Player");
        System.out.println("2. Player vs Computer (Komputer mulai)");
        System.out.println("3. Computer vs Player (Anda mulai)");
        System.out.print("Masukkan pilihan (1-3): ");
        
        // Validasi input mode permainan
        int mode = sc.nextInt();
        while (mode < 1 || mode > 3) {
            System.out.print("Input tidak valid. Masukkan 1-3: ");
            mode = sc.nextInt();
        }

        // Menentukan giliran pertama berdasarkan mode
        int turn = -1; // Default: Komputer (X) mulai pertama
        if (mode == 1) {
            System.out.println("\nMode: Player vs Player");
            turn = 1; // Player 1 (O) mulai
        } else if (mode == 3) {
            System.out.println("\nMode: Computer vs Player (Anda mulai)");
            turn = 1; // Player (O) mulai
        } else {
            System.out.println("\nMode: Player vs Computer (Komputer mulai)");
            // Tetap turn = -1 (Komputer/X mulai)
        }

        boards board = new boards(turn);  // Inisialisasi papan permainan
        System.out.println("\nPermainan dimulai! (Input: 0-2)");
        board.disp();  // Menampilkan papan awal

        // Loop utama permainan
        while (!board.gameOver()) {
            if (board.getTurn() == -1) {  // Giliran X
                if (mode == 1) {  // Mode Player vs Player
                    System.out.println("\nGiliran Player 2 (X)");
                    int row = -1, col = -1;
                    boolean validInput = false;
                    // Validasi input posisi
                    while (!validInput) {
                        System.out.print("Baris (0-2): ");
                        row = sc.nextInt();
                        System.out.print("Kolom (0-2): ");
                        col = sc.nextInt();
                        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
                            if (board.setBoard(row, col)) {
                                validInput = true;
                            } else {
                                System.out.println("Posisi sudah terisi!");
                            }
                        } else {
                            System.out.println("Input harus 0-2!");
                        }
                    }
                } else {  // Mode vs Komputer
                    System.out.println("\nKomputer (X) sedang berpikir...");
                    board.bestMove();  // Komputer menentukan langkah terbaik
                }
                board.disp();  // Tampilkan papan setelah langkah
            } else {  // Giliran O
                System.out.println("\nGiliran Anda (O)");
                int row = -1, col = -1;
                boolean validInput = false;
                // Validasi input posisi
                while (!validInput) {
                    System.out.print("Baris (0-2): ");
                    row = sc.nextInt();
                    System.out.print("Kolom (0-2): ");
                    col = sc.nextInt();
                    if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
                        if (board.setBoard(row, col)) {
                            validInput = true;
                        } else {
                            System.out.println("Posisi sudah terisi!");
                        }
                    } else {
                        System.out.println("Input harus 0-2!");
                    }
                }
                board.disp();  // Tampilkan papan setelah langkah
            }
        }

        // Menampilkan hasil akhir permainan
        int winner = board.winner();
        System.out.println("\n=== HASIL AKHIR ===");
        if (winner == -1) {
            System.out.println("X Menang!");
        } else if (winner == 1) {
            System.out.println("O Menang!");
        } else {
            System.out.println("Seri!");
        }
        sc.close();  // Tutup scanner
    }
}