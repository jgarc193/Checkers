public class chip extends Piece{
    public chip(int color, int col, int row) {
        super(color, col, row);
        if(color == GamePanel.RED){
            image = getImage("/piece/red-piece");
        }
        else{
            image = getImage("/piece/black-piece");
        }
    }
}
