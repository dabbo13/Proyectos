import java.util.ArrayList;

public class Board {
    private Piece[][] board = new Piece[8][8];
    private Boolean[][] position = new Boolean[8][8];

    public Board(){
        Piece wPawn1 = new Piece(Colors.White, Pieces.Pawn, 0, 6);
        Piece wPawn2 = new Piece(Colors.White, Pieces.Pawn, 1, 6);
        Piece wPawn3 = new Piece(Colors.White, Pieces.Pawn, 2, 6);
        Piece wPawn4 = new Piece(Colors.White, Pieces.Pawn, 3, 6);
        Piece wPawn5 = new Piece(Colors.White, Pieces.Pawn, 4, 6);
        Piece wPawn6 = new Piece(Colors.White, Pieces.Pawn, 5, 6);
        Piece wPawn7 = new Piece(Colors.White, Pieces.Pawn, 6, 6);
        Piece wPawn8 = new Piece(Colors.White, Pieces.Pawn, 7, 6);
        Piece bPawn1 = new Piece(Colors.Black, Pieces.Pawn, 0, 1);
        Piece bPawn2 = new Piece(Colors.Black, Pieces.Pawn, 1, 1);
        Piece bPawn3 = new Piece(Colors.Black, Pieces.Pawn, 2, 1);
        Piece bPawn4 = new Piece(Colors.Black, Pieces.Pawn, 3, 1);
        Piece bPawn5 = new Piece(Colors.Black, Pieces.Pawn, 4, 1);
        Piece bPawn6 = new Piece(Colors.Black, Pieces.Pawn, 5, 1);
        Piece bPawn7 = new Piece(Colors.Black, Pieces.Pawn, 6, 1);
        Piece bPawn8 = new Piece(Colors.Black, Pieces.Pawn, 7, 1);
        Piece wRook1 = new Piece(Colors.White, Pieces.Rook, 0, 1);
        Piece wRook2 = new Piece(Colors.White, Pieces.Rook, 0, 1);
        Piece bRook1 = new Piece(Colors.Black, Pieces.Rook, 0, 1);
        Piece bRook2 = new Piece(Colors.Black, Pieces.Rook, 0, 1);
        Piece wKnight1 = new Piece(Colors.White, Pieces.Knight, 0, 1);
        Piece wKnight2 = new Piece(Colors.White, Pieces.Knight, 0, 1);
        Piece bKnight1 = new Piece(Colors.Black, Pieces.Knight, 0, 1);
        Piece bKnight2 = new Piece(Colors.Black, Pieces.Knight, 0, 1);
        Piece wBishop1 = new Piece(Colors.White, Pieces.Bishop, 0, 1);
        Piece wBishop2 = new Piece(Colors.White, Pieces.Bishop, 0, 1);
        Piece bBishop1 = new Piece(Colors.Black, Pieces.Bishop, 0, 1);
        Piece bBishop2 = new Piece(Colors.Black, Pieces.Bishop, 0, 1);
        Piece wQueen = new Piece(Colors.White, Pieces.Queen, 0, 1);
        Piece bQueen = new Piece(Colors.Black, Pieces.Queen, 0, 1);
        Piece wKing = new Piece(Colors.White, Pieces.King, 0, 1);
        Piece bKing = new Piece(Colors.Black, Pieces.King, 0, 1);

    }
    public void printBoard() {
        for (int r = 0; r < 8; r++) {
            System.out.print((8 - r) + " ");
            for (int c = 0; c < 8; c++) {
                Piece p = board[r][c];
                System.out.print((p == null ? "--" : p.toString()) + " ");
            }
            System.out.println();
        }
        System.out.println("   a  b  c  d  e  f  g  h");
    }
}
