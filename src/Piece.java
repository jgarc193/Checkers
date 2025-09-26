import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Piece {
    public BufferedImage image;
    public int x;
    public int y;
    public int col;
    public int row;
    public int preCol;
    public int preRow;
    public int color;
    public Piece(int color, int col, int row){
        this.color = color;
        this.col = col;
        this.row = row;
        x = getX(col);
        y = getY(row);
        preCol = col;
        preRow = row;
    }
    //Here I get my pieces to set up in board
    public BufferedImage getImage(String imagePath){
        BufferedImage image = null;
        try{
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
        } catch(IOException e){
            e.printStackTrace();
        }
        return image;
    }
    //Getting positions for movements
    public int getX(int col){
        return col*Board.squareSize;
    }
    public int getY(int row){
        return row* Board.squareSize;
    }
    public int getCol(int x){
        return (x+ Board.halfSquareSize) / Board.squareSize;
    }
    public int getRow(int y){
        return (y+ Board.halfSquareSize)/ Board.squareSize;
    }
    public void updatePosition(){
        x= getX(col);
        y = getY(row);
        preCol = getCol(x);
        preRow = getRow(y);
    }
    //method to make piece appear
    public void draw(Graphics2D g2){
        g2.drawImage(image,x,y,Board.squareSize,Board.squareSize,null);
    }

}
