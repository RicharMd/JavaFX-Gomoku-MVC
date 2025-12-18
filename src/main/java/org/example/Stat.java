package org.example;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.util.Stack;

public class Stat {
    static    int row=15;
    static      int col=15;
    static     int target_r=-1;
    static     int target_cl=-1;
    static      IntegerProperty white_pieces_num=new SimpleIntegerProperty(0);
   static       IntegerProperty black_pieces_num=new SimpleIntegerProperty(0);
    static         double deviation_value_x=32;
     static        double deviation_value_y=32;
    static boolean isVisible=true;
    static IntegerProperty white_peektime=new SimpleIntegerProperty(3);
    static IntegerProperty black_peektime=new SimpleIntegerProperty(3);
    static boolean isBlindFold=false;

    int chessboard_w=950;
    static Stack<String> orderOfPieces=new Stack<>();
    static Stack<String> redoOrder=new Stack<>();
    static    int[][] chessboard_loc=new int[row][col];//0->no pieces;   1->white;   2->black
    static int time=30;



}
