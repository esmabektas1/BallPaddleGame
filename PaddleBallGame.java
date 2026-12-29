/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package paddleballgame;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class MovePanel extends JPanel{
    private int ballX=250;
    private int ballY=50;
    private int ballSize=20;
    private int dx=4; //yatay hız
    private int dy=4;//dikey hız
    
    private int paddleX=200;
    private int paddleWidth=100;
    private int paddleHeight=15;
    
    private boolean dragging=false;
    
    
    private Timer timer;
    
    
    public MovePanel(){
        setPreferredSize(new Dimension(500,600));
        setBackground(Color.BLACK);
        
        addMouseListener(new MouseAdapter(){
            @Override
            public void mouseReleased(MouseEvent e) {
                dragging =false;
            }

            @Override
            public void mousePressed(MouseEvent e) {
                int paddleY=getHeight()-40;
                if(e.getX()>=paddleX && e.getX()<= paddleX+paddleWidth && e.getY()>=paddleY &&e.getY()<=paddleY+paddleHeight){
                    dragging=true;
                }
            }            
        
        });
        addMouseMotionListener(new MouseMotionAdapter(){
            @Override
            public void mouseDragged(MouseEvent e) {
            if(dragging){
                    paddleX=e.getX()-paddleWidth/2;
                
                if(paddleX<0){
                    paddleX=0;
                }else if(paddleX+paddleWidth> getWidth()){
                    paddleX=getWidth()-paddleWidth;  //duvara çarpınca geri dönsün
                }
                repaint();
            }   
            }
            
        });
        timer=new Timer(16,e->{
            updateGame();
            repaint();
            
        });
        timer.start();
        
       
    }
    
    private void updateGame(){
        ballX+=dx;
        ballY+=dy;
        int paddleY=getHeight()-40;
        
        if(ballX<=0 || ballX+ballSize>=getWidth()){
            dx=-dx;
        }
        if(ballY<=0 || ballY+ballSize>=getHeight()){
            dy=-dy;
        }
        
        if (dy > 0 &&
            ballY + ballSize >= paddleY &&
            ballY + ballSize <= paddleY + paddleHeight + Math.abs(dy) &&
            ballX + ballSize >= paddleX &&
            ballX <= paddleX + paddleWidth) {
            dy = -dy;
            ballY = paddleY - ballSize;
        }
        
        
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int paddleY = getHeight() - 40;

        g.setColor(Color.WHITE);
        g.fillOval(ballX, ballY, ballSize, ballSize);

        g.setColor(Color.CYAN);
        g.fillRect(paddleX, paddleY, paddleWidth, paddleHeight);
    }
    
    
}


public class PaddleBallGame {

    
    public static void main(String[] args) {
        JFrame frame=new JFrame("paddle ball game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MovePanel());
            frame.pack();
            
            frame.setVisible(true);
        
        
    }
    
}
