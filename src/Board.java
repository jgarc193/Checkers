import java.awt.*;

public class Board {
    int maxCol = 8;
    int maxRow = 8;
    public static int squareSize = 100;
    public static int halfSquareSize = squareSize/2;

    public void draw(Graphics2D g2){
        int c =0;
        for(int row = 0; row<maxRow;row++){
            for(int col = 0; col < maxCol; col++){
                if(c==0){
                    g2.setColor(new Color(225,0,0));
                    c=1;
                }
                else {
                    g2.setColor(new Color(0,0,0));
                    c=0;
                }
                    g2.fillRect(col * squareSize, row * squareSize, squareSize, squareSize);
            }
            if(c==0){
                c=1;
            }
            else{
                c=0;
            }
        }
    }
}
