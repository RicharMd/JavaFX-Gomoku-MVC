package org.example;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Chessboard extends Canvas {
    Image chessboard=new Image("Chessboard3.png");
    Image black_p=new Image("black_p.png");
    Image white_p=new Image("white_p.png");
    public Chessboard(double w,double h){
        super(w,h);

    }
    public void draw(){
        GraphicsContext graphicsContext=this.getGraphicsContext2D();
        graphicsContext.clearRect(0,0,this.getWidth(),this.getHeight());
        //draw chess board
        graphicsContext.drawImage(chessboard,0,0);
        //draw target circle
        if(Stat.target_r>=0&&Stat.target_cl>=0){
            if(Pieces.piecetype==2){
                graphicsContext.setFill(Color.rgb(0,0,0,0.4));
            }else if(Pieces.piecetype==1){
                graphicsContext.setFill(Color.rgb(255,255,255,0.4));
            }
        graphicsContext.fillOval(Stat.target_cl*(new Pieces().pieces_w)+Stat.deviation_value_x,Stat.target_r*(new Pieces().pieces_h)+Stat.deviation_value_y,new Pieces().pieces_w,new Pieces().pieces_w);
        }
        //draw pieces
        if (Stat.isVisible) {
            for (int i = 0; i <Stat.row ; i++) {
                for (int j = 0; j <Stat.col ; j++) {
                    if(Stat.chessboard_loc[i][j]==1){
                        //draw white pieces
                        graphicsContext.drawImage(white_p,j*(new Pieces().pieces_w)+Stat.deviation_value_x,i*(new Pieces().pieces_h)+Stat.deviation_value_y);



                    } else if(Stat.chessboard_loc[i][j]==2){
                        //draw black pieces
                        graphicsContext.drawImage(black_p,j*(new Pieces().pieces_w)+Stat.deviation_value_x,i*(new Pieces().pieces_h)+Stat.deviation_value_y);




                    }


                }

            }

        }

    }
}
