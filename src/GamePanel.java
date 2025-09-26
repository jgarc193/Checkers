import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {
    public static final int width = 1100;
    public static final int height = 800;
    final int FPS = 60;
    Thread gameThread;
    Board board = new Board();
    mouse mouse = new mouse();

    public static ArrayList<Piece> piece = new ArrayList<>();
    public static ArrayList<Piece> simPieces = new ArrayList<>();
    Piece activeP;
    public static final int RED =0;
    public static final int BLACK =1;
    //int currentColor = RED;
    public GamePanel(){
        setPreferredSize(new Dimension(width,height));
        setBackground(Color.black);
        setPieces();
        copyPieces(piece, simPieces);
        addMouseMotionListener(mouse);
        addMouseListener(mouse);
    }
    // Here
    private void update(){
        //When pressed
        if(mouse.pressed){
            if(activeP == null){
                for(Piece piece: simPieces){
                    //Will make black pieces move
                    if(piece.color == (BLACK) && piece.col == mouse.x/Board.squareSize && piece.row == mouse.y/Board.squareSize){
                        activeP = piece;
                    }
                    //else will make red pieces move
                    else if (piece.color == (RED) && piece.col == mouse.x/Board.squareSize && piece.row == mouse.y/Board.squareSize){
                        activeP = piece;
                    }
                }
            }
            else{
                simulate();
            }
        }
        //when released
        if(!mouse.pressed){
            if(activeP != null){
                activeP.updatePosition();
                activeP=null;
            }
        }
    }
    //method so pieces can fit perfectly in squares
    private void simulate(){
        activeP.x = mouse.x- Board.halfSquareSize;
        activeP.y = mouse.y- Board.halfSquareSize;
        activeP.col = activeP.getCol(activeP.x);
        activeP.row = activeP.getRow(activeP.y);
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        board.draw(g2);

        for(Piece p: simPieces){
            p.draw(g2);
        }
        if(activeP != null){
            g2.setColor(Color.white);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER,0.7f));
            g2.fillRect(activeP.col*Board.squareSize,activeP.row*Board.squareSize,Board.squareSize,Board.squareSize);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER,1f));

            activeP.draw(g2);
        }
    }
    @Override
    public void run(){
        double drawInterval = 1000000000/FPS;
        double delta =0;
        //measures elapsed time and will update
        long lastTime = System.nanoTime();
        long currentTime;

        while(gameThread != null){
            currentTime = System.nanoTime();
            delta += (currentTime = lastTime)/drawInterval;
            lastTime = currentTime;

            if(delta >= 1){
                update();
                repaint();
                delta--;
            }
        }
    }
    public void launchGame(){
        gameThread = new Thread(this);
        gameThread.start();
    }
    // sets up position for start of game
    public void setPieces(){
        //red team
        piece.add(new chip(RED,0,7));
        piece.add(new chip(RED,2,7));
        piece.add(new chip(RED,4,7));
        piece.add(new chip(RED,6,7));
        piece.add(new chip(RED,1,6));
        piece.add(new chip(RED,3,6));
        piece.add(new chip(RED,5,6));
        piece.add(new chip(RED,7,6));
        piece.add(new chip(RED,0,5));
        piece.add(new chip(RED,2,5));
        piece.add(new chip(RED,4,5));
        piece.add(new chip(RED,6,5));
        //black team
        piece.add(new chip(BLACK,1,0));
        piece.add(new chip(BLACK,3,0));
        piece.add(new chip(BLACK,5,0));
        piece.add(new chip(BLACK,7,0));
        piece.add(new chip(BLACK,0,1));
        piece.add(new chip(BLACK,2,1));
        piece.add(new chip(BLACK,4,1));
        piece.add(new chip(BLACK,6,1));
        piece.add(new chip(BLACK,1,2));
        piece.add(new chip(BLACK,3,2));
        piece.add(new chip(BLACK,5,2));
        piece.add(new chip(BLACK,7,2));
    }
    private void copyPieces(ArrayList<Piece> source, ArrayList<Piece>target){
        target.clear();
        for(int i = 0; i< source.size();i++){
            target.add(source.get(i));
        }
    }
}
