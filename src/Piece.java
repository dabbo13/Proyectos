public class Piece {
    private Colors color;
    private Pieces piece;
    private int colI;
    private int rowI;

    public Piece(Colors color, Pieces piece, int colI, int rowI){
        this.color = color;
        this.piece = piece;
        this.rowI = rowI;
        this.colI = colI;
    }
    public String toString(){
        if(this.color == Colors.White){
            return "White" + piece.name().charAt(0);
        }else {
            return "Black" + piece.name().charAt(0);
        }
    }
}
