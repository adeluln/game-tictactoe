package tictactoe;
public class boards {
    private int[][] data;   // menyimpan nilai 0 (kosong), 1 (O), -1 (X)
    private int turn;       // giliran: 1 (O) atau -1 (X)
    
    // Constructor inisialisasi papan kosong dan giliran pertama
    public boards(int turn) {
        this.data = new int[3][3];
        this.turn = turn;
    }
    
    // Menampilkan papan permainan ke console
    public void disp() {
        System.out.println("    0   1   2"); // Header kolom 0-2
        for(int i = 0; i < 3; i++) {
            System.out.print(i + " "); // Nomor baris 0-2
            for(int j = 0; j < 3; j++) {
                switch(this.data[i][j]) {
                    case 0  -> System.out.print(" - ");  // Kosong
                    case -1 -> System.out.print(" X ");  // Pemain X
                    case 1  -> System.out.print(" O ");  // Pemain O
                }
                if(j < 2) System.out.print("|"); // Pemisah kolom
            }
            System.out.println();
            if(i < 2) System.out.println("   ---------"); // Pemisah baris
        }
        System.out.println();
    }
    
    // Mengisi papan jika kotak valid dan kosong, return true jika berhasil
    public boolean setBoard(int brs, int kol) {
        if(brs < 0 || brs > 2 || kol < 0 || kol > 2) {
            return false; // Posisi di luar papan
        }
        if(this.data[brs][kol] == 0) {
            this.data[brs][kol] = turn;
            turn = -turn; // Ganti giliran pemain
            return true;
        }
        return false; // Kotak sudah terisi
    }
    
    // Mengecek pemenang, return 1 (O), -1 (X), atau 0 (belum ada pemenang)
    public int winner() {
        // Cek baris
        for(int i = 0; i < 3; i++) {
            int sum = data[i][0] + data[i][1] + data[i][2];
            if(sum == 3) return 1;   // O menang
            if(sum == -3) return -1;  // X menang
        }
        
        // Cek kolom
        for(int j = 0; j < 3; j++) {
            int sum = data[0][j] + data[1][j] + data[2][j];
            if(sum == 3) return 1;
            if(sum == -3) return -1;
        }
        
        // Cek diagonal
        int diag1 = data[0][0] + data[1][1] + data[2][2];
        int diag2 = data[0][2] + data[1][1] + data[2][0];
        if(diag1 == 3 || diag2 == 3) return 1;
        if(diag1 == -3 || diag2 == -3) return -1;
        
        return 0; // Tidak ada pemenang
    }
    
    // Mengecek apakah permainan sudah selesai (ada pemenang atau seri)
    public boolean gameOver() {
        return winner() != 0 || !hasEmptyCell();
    }
    
    // Mengecek apakah masih ada kotak kosong di papan
    private boolean hasEmptyCell() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if(data[i][j] == 0) return true;
            }
        }
        return false;
    }
    
    // Mereset papan ke kondisi kosong
    public void resetBoard() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                data[i][j] = 0;
            }
        }
    }

    // Algoritma Minimax untuk menentukan langkah terbaik AI
    private int minimax(int[][] board, int player) {
        int result = checkWinner(board);
        if(result != 0) return result * player;
        
        if(!hasMovesLeft(board)) return 0; // Seri
        
        int bestScore = Integer.MIN_VALUE;
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if(board[i][j] == 0) {
                    board[i][j] = player;
                    int score = -minimax(board, -player); // Rekursif
                    board[i][j] = 0;
                    bestScore = Math.max(score, bestScore);
                }
            }
        }
        return bestScore;
    }
    
    // Mengecek apakah masih ada langkah yang mungkin
    private boolean hasMovesLeft(int[][] board) {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if(board[i][j] == 0) return true;
            }
        }
        return false;
    }
    
    // Mengecek pemenang untuk board tertentu (helper untuk minimax)
    private int checkWinner(int[][] board) {
        // Cek baris dan kolom
        for(int i = 0; i < 3; i++) {
            int row = board[i][0] + board[i][1] + board[i][2];
            int col = board[0][i] + board[1][i] + board[2][i];
            if(row == 3 || col == 3) return 1;
            if(row == -3 || col == -3) return -1;
        }
        
        // Cek diagonal
        int diag1 = board[0][0] + board[1][1] + board[2][2];
        int diag2 = board[0][2] + board[1][1] + board[2][0];
        if(diag1 == 3 || diag2 == 3) return 1;
        if(diag1 == -3 || diag2 == -3) return -1;
        
        return 0;
    }

    // Menentukan langkah terbaik untuk AI menggunakan minimax
    public void bestMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] move = {-1, -1}; // Inisialisasi dengan nilai invalid
        
        // Evaluasi semua kemungkinan langkah
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if(data[i][j] == 0) {
                    data[i][j] = turn;
                    int score = -minimax(data, -turn);
                    data[i][j] = 0;
                    
                    if(score > bestScore) {
                        bestScore = score;
                        move[0] = i;
                        move[1] = j;
                    }
                }
            }
        }
        
        // Eksekusi langkah terbaik jika ditemukan
        if(move[0] != -1) {
            setBoard(move[0], move[1]);
        }
    }

    // Getter untuk mengetahui giliran saat ini
    public int getTurn() {
        return turn;
    }
}
