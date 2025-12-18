package org.example;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.awt.*;
import java.lang.reflect.Array;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class Gamefuction {
    public static void ListenForMouseEvent(Stage stage, Scene play_scene, Chessboard cb,ToggleButton button2,ToggleButton view){
    //鼠标点击事件（下棋）
        cb.setOnMouseClicked(clicked_event->{
            double piece_locX=clicked_event.getX();
            double piece_locY=clicked_event.getY();
            int piece_col= (int) ((piece_locX-(new Stat().deviation_value_x))/(new Pieces().pieces_w));
            int piece_row= (int) ((piece_locY-(new Stat().deviation_value_y))/(new Pieces().pieces_w));

            if(piece_row>=15){
                piece_row=14;
            }
            if(piece_col>=15){
                piece_col=14;
            }

            if(Stat.chessboard_loc[piece_row][piece_col]==0){
                new Stat().chessboard_loc[piece_row][piece_col]=Pieces.piecetype;
                Stat.orderOfPieces.add(piece_row+","+piece_col);
                Stat.time=30;
                if(Stat.isBlindFold){
                    if(Stat.isVisible){
                        view.fire();
                    }
                }
                cb.draw();
                if(isWin(Stat.chessboard_loc)){
                    System.out.println("win");
                    afterWin(stage,play_scene,cb,button2);
                } else if (isDraw(Stat.chessboard_loc)) {
                    afterDraw(stage,play_scene,cb,button2);
                } else {
                    if(Pieces.piecetype==2){
                        Pieces.piecetype=1;
                        Pieces.pieceType.setValue(1);
                        Stat.black_pieces_num.setValue(Stat.black_pieces_num.getValue()+1);
                    } else {
                        Pieces.piecetype=2;
                        Pieces.pieceType.setValue(2);
                        Stat.white_pieces_num.setValue(Stat.white_pieces_num.getValue()+1);

                    }
                }

            } else {
                Alert warning=new Alert(Alert.AlertType.WARNING);
                warning.setHeaderText(null);
                warning.setTitle("WARNING");
                warning.setContentText("There has already been a piece ! ! !");
//                warning.getButtonTypes().clear();
                warning.show();
                PauseTransition pause=new PauseTransition(Duration.seconds(2));
                pause.play();
                pause.setOnFinished(actionEvent -> {
                    warning.close();

                });
            }


        });
    //鼠标在上面移动时候的定位框显示
       cb.setOnMouseMoved(move_event->{
           double piece_locX=move_event.getX();
           double piece_locY=move_event.getY();

           Stat.target_cl=(int) ((piece_locX-(new Stat().deviation_value_x))/(new Pieces().pieces_w));
           Stat.target_r=(int) ((piece_locY-(new Stat().deviation_value_y))/(new Pieces().pieces_w));
           if(Stat.target_r>=15){
               Stat.target_r=14;
           }
           if(Stat.target_cl>=15){
               Stat.target_cl=14;
           }
           cb.draw();
       });
        //鼠标脱离屏幕后消除提示框
        cb.setOnMouseExited(exit->{
            Stat.target_r=-1;
            Stat.target_cl=-1;
            cb.draw();
        });
    }
    public static  boolean isWin(int[][] cb){
        return isWinCol(cb)||isWinRow(cb)||isWinDia(cb);
    }
    public static boolean isWinRow(int[][] cb){

        for (int i = 0; i <15 ; i++) {
            int col=0;
            while (col<15){
                if(cb[i][col]==Pieces.piecetype){
                    int cnt=0;
                    while(col<15&&cb[i][col]==Pieces.piecetype){
                        cnt++;
                        col++;
                        if(cnt==5){
                            return true;
                        }
                    }

                } else {
                    col++;
                }
            }
        }
        return false;
    }
    public static  boolean isWinCol(int[][] cb){
        for (int col = 0; col <15 ; col++) {
            int row=0;
            while (row<15){
                if(cb[row][col]==Pieces.piecetype){
                    int cnt=0;
                    while(row<15&&cb[row][col]==Pieces.piecetype){
                        cnt++;
                        row++;
                        if(cnt==5){
                            return true;
                        }
                    }
                    if(cnt==5){
                        return true;
                    }
                } else {
                    row++;
                }
            }
        }
        return false;
    }
    public static  boolean isWinDia(int[][] cb){
//        for (int i = 0; i <cb.length ; i++) {
//            int cnt=0;
//            for (int j = 0; i+j <cb.length-4 ; j++) {
//                if(cb[i+j][j]==Pieces.piecetype){
//                    cnt++;
//                } else {
//                    cnt=0;
//                }
//                if(cnt==5){
//                    return true;
//                }
//            }
//            cnt=0;
//            for(int j=0;i+j<cb.length-4;j++){
//                if(cb[j][j+i]==Pieces.piecetype){
//                    cnt++;
//                } else {
//                    cnt=0;
//                }
//                if(cnt==5){
//                    return true;
//                }
//            }
//
//            cnt=0;
//            for (int j = 0; 14-i-j>4 ; j++) {
//                if(cb[14-i-j][j]==Pieces.piecetype){
//                    cnt++;
//                }else {
//                    cnt=0;
//                }
//                if (cnt==5){
//                    return true;
//                }
//            }
//
//
//            cnt=0;
//            for (int j = 0; j+i <11 ; j++) {
//                if(cb[14-j][j+i]==Pieces.piecetype){
//                    cnt++;
//                }else {
//                    cnt=0;
//                }
//                if (cnt==5){
//                    return true;
//                }
//            }
//
//        }
        int cnt=0;
        int m = cb.length;
        int n = cb[0].length;
        int di = 0;
        //右上左下检索方向
        int[][] dirs1 = {{-1,1},
                {1,-1}};

        //左上右下检索方向
        int[][] dirs2 = {{1, 1},
                {-1, -1}};

        //右上左下起始位置
        int row1= 0,col1 = 0;

        //左上右下起始位置
        int row2= 0,col2 = n-1;

        //右上到左下
        for (int i = 0; i < m * n; i++) {
            if(cb[row1][col1]==Pieces.piecetype){
                cnt++;
            } else {
                cnt=0;
            }

            if(cnt==5){
                return true;
            }
            row1 = row1 + dirs1[di][0];
            col1 = col1 + dirs1[di][1];

            if (col1 >= n) {
                col1 = n - 1;
                row1 += 2;
                di = 1 - di;
                cnt=0;
            }
            if (row1>= m) {
                row1= m - 1;
                col1 += 2;
                di = 1 - di;
                cnt=0;
            }
            if (row1 < 0) {
                row1 = 0;
                di = 1 - di;
                cnt=0;
            }
            if (col1 < 0) {
                col1 = 0;
                di = 1 - di;
                cnt=0;
            }
        }

        //左上到右下
        di=0;
        for (int i = 0; i < m * n; i++) {
            if (cb[row2][col2] == Pieces.piecetype) {
                cnt++;
            } else {
                cnt = 0;
            }
            if (cnt == 5) {
                return true;
            }
            row2 = row2 + dirs2[di][0];
            col2 = col2 + dirs2[di][1];
            if (col2 < 0) {
                col2 = 0;
                row2 += 2;
                di = 1 - di;
                cnt=0;
            }
            if (row2 >= m) {
                row2 = m - 1;
                col2 -= 2;
                di = 1 - di;
                cnt=0;
            }
            if (col2 >= n) {
                col2 = n - 1;
                di = 1 - di;
                cnt=0;
            }

            if (row2 < 0) {
                row2 = 0;
                di = 1 - di;
                cnt=0;
            }


        }
        return false;
    }
    //action after win the game
    public static void afterWin(Stage stage,Scene play_scene,Chessboard cb,ToggleButton button2){
        Text congratulation=new Text();
        if (Pieces.piecetype==2) {
            congratulation = new Text("Black pieces win the Game!!");
        } else if (Pieces.piecetype==1){
            congratulation = new Text("White pieces win the Game!!");
        }
        congratulation.setFont(new Font("Ink Free",80));
            Button button=new Button("play again");
            button.setPrefSize(200,50);
            //按钮事件监听连接
            button.setOnAction(event->{
                if (!Stat.isVisible){
                    button2.fire();
                }
                ReNewGame(cb);
                stage.setScene(play_scene);
            });


            BorderPane pane=new BorderPane();
            pane.setCenter(congratulation);
            HBox hBox=new HBox();
            hBox.getChildren().add(button);
            hBox.setAlignment(Pos.CENTER);
            pane.setBottom(hBox);
            pane.setStyle("-fx-background-color: pink");
            stage.setScene(new Scene(pane,1000,500));



    }

    public static void ReNewGame(Chessboard cb) {
        for (int i = 0; i <Stat.chessboard_loc.length ; i++) {
            for (int j = 0; j < Stat.chessboard_loc[0].length; j++) {
                Stat.chessboard_loc[i][j]=0;
            }
        }
        Stat.target_r=-1;
        Stat.target_cl=-1;
        Pieces.piecetype=2;
        Pieces.pieceType.setValue(2);
        Stat.orderOfPieces.empty();
        Stat.redoOrder.empty();
        Stat.black_pieces_num.setValue(0);
        Stat.white_pieces_num.setValue(0);
        Stat.black_peektime.setValue(3);
        Stat.white_peektime.setValue(3);
        Stat.time=30;

        cb.draw();
    }
    public static void ListenForFunction(Stage stage,Scene paly_scene,BorderPane rootpane, Chessboard cb, Button button, ToggleButton button2, Button button3, MenuItem replay, MenuItem reset, MenuItem exit, ToggleButton view, Label timer, Timeline timeline, Button draw, Button lose){
        //undo
        button.setOnAction(actionEvent -> {
            String[] lastPieceLoc=new String[2];
            if(!Stat.orderOfPieces.isEmpty()){
               String t=Stat.orderOfPieces.pop();
               lastPieceLoc=t.split(",");
                Stat.redoOrder.add(t);
                Stat.chessboard_loc[Integer.parseInt(lastPieceLoc[0])][Integer.parseInt(lastPieceLoc[1])]=0;
                if(Pieces.piecetype==2){
                    Pieces.piecetype=1;
                    Stat.white_pieces_num.setValue( Stat.white_pieces_num.getValue()-1);
                } else {
                    Pieces.piecetype=2;
                    Stat.black_pieces_num.setValue( Stat.black_pieces_num.getValue()-1);
                }
                Stat.time=30;
            } else {
                Alert warning=new Alert(Alert.AlertType.WARNING);
                warning.setTitle("WARNING");
                warning.setHeaderText(null);
                warning.setContentText("There is no piece to undo");
                warning.show();
                PauseTransition pause=new PauseTransition(Duration.seconds(2));
                pause.play();
                pause.setOnFinished(actionEvent1 -> {
                    warning.close();

                });
            }
            cb.draw();
        });
        //Blindfold chess
        button2.setOnAction(actionEvent -> {
            if(button2.isSelected()){
                button2.setStyle("-fx-background-color:pink;-fx-border-color: black;");
                Stat.isVisible=false;
                Stat.isBlindFold=true;
            } else {
                button2.setStyle(null);
                Stat.isVisible=true;
                Stat.isBlindFold=false;
            }
            cb.draw();
        });


        //redo
        button3.setOnAction(actionEvent -> {
            String[] lastPieceLoc=new String[2];
            if(!Stat.redoOrder.isEmpty()){
                String t=Stat.redoOrder.pop();
                lastPieceLoc=t.split(",");
                Stat.orderOfPieces.add(t);
                Stat.chessboard_loc[Integer.parseInt(lastPieceLoc[0])][Integer.parseInt(lastPieceLoc[1])]=Pieces.piecetype;
                if(Pieces.piecetype==2){
                    Pieces.piecetype=1;
                    Stat.black_pieces_num.setValue( Stat.black_pieces_num.getValue()+1);
                } else {
                    Pieces.piecetype=2;
                    Stat.white_pieces_num.setValue( Stat.white_pieces_num.getValue()+1);
                }
                Stat.time=30;
            } else {
                Alert warning=new Alert(Alert.AlertType.WARNING);
                warning.setHeaderText(null);
                warning.setTitle("WARNING");
                warning.setContentText("There is no piece to redo");
                warning.show();
                PauseTransition pause=new PauseTransition(Duration.seconds(2));
                pause.play();
                pause.setOnFinished(actionEvent1 -> {
                    warning.close();
                });
            }
            cb.draw();
        });

        //reset
        reset.setOnAction(actionEvent -> {
            StackPane resetPane=getResetPane(cb,rootpane);
            rootpane.setCenter(resetPane);
        });

        replay.setOnAction(actionEvent -> {
            ReNewGame(cb);
        });

        //exit
        exit.setOnAction(actionEvent -> {
            Platform.exit();
        });

        //view
        view.setOnAction(actionEvent -> {
            if(view.isSelected()){
                view.setStyle("-fx-background-color:pink;-fx-border-color: black;");
                if (Stat.isBlindFold) {
                    if(Pieces.piecetype==2){
                        if (Stat.black_peektime.greaterThan(0).get()) {
                            Stat.black_peektime.setValue(Stat.black_peektime.getValue()-1);
                            Stat.isVisible=true;
                            cb.draw();
                        } else {
                            Alert warning=new Alert(Alert.AlertType.WARNING);
                            warning.setHeaderText(null);
                            warning.setTitle("WARNING");
                            warning.setContentText("There is no chance for player 1 to view...");
                            warning.show();
                            PauseTransition pause=new PauseTransition(Duration.seconds(2));
                            pause.play();
                            pause.setOnFinished(actionEvent1 -> {
                                warning.close();

                            });
                            view.fire();
                        }
                    } else {
                        if (Stat.white_peektime.greaterThan(0).get()) {
                            Stat.white_peektime.setValue(Stat.white_peektime.getValue()-1);
                            Stat.isVisible=true;
                            cb.draw();
                        } else {
                            Alert warning=new Alert(Alert.AlertType.WARNING);
                            warning.setHeaderText(null);
                            warning.setTitle("WARNING");
                            warning.setContentText("There is no chance for player 2 to view...");
                            warning.show();
                            PauseTransition pause=new PauseTransition(Duration.seconds(2));
                            pause.play();
                            pause.setOnFinished(actionEvent1 -> {
                                warning.close();

                            });
                            view.fire();
                        }
                    }
                } else {
                    Alert warning=new Alert(Alert.AlertType.WARNING);
                    warning.setHeaderText(null);
                    warning.setTitle("WARNING");
                    warning.setContentText("This is not blindfold chess mode , you can't view");
                    warning.show();
                    PauseTransition pause=new PauseTransition(Duration.seconds(2));
                    pause.play();
                    pause.setOnFinished(actionEvent1 -> {
                        warning.close();

                    });
                    view.fire();
                }
            } else {
                view.setStyle(null);
                if(Stat.isBlindFold){
                    Stat.isVisible=false;
                    cb.draw();
                }
            }
        });


        //clock

        KeyFrame keyFrame=new KeyFrame(Duration.seconds(1),actionEvent -> {
            Date date=new Date();
            if(Stat.time>=1)
                Stat.time--;
            else {
                Stat.time=30;
                if(Pieces.piecetype==2){
                    Pieces.piecetype=1;
                    Pieces.pieceType.setValue(1);
                } else {
                    Pieces.piecetype=2;
                    Pieces.pieceType.setValue(2);
                }

            }
            cb.draw();
            DateFormat fortime = new SimpleDateFormat("HH:mm:ss");
            timer.setText(fortime.format(date) + "  Timer :"+ Stat.time);
        });
        timeline.getKeyFrames().add(keyFrame);
        timeline.play();


        //draw
        draw.setOnAction(actionEvent -> {
            afterDraw(stage,paly_scene,cb,button2);
        });
        //lose
        lose.setOnAction(actionEvent -> {
            if(Pieces.piecetype==1){
                Pieces.piecetype=2;
            } else {
                Pieces.piecetype=1;
            }
            afterWin(stage,paly_scene,cb,button2);
        });
    }
    public static boolean isDraw(int[][] cb){
        int cnt=0;
        for (int i = 0; i < cb.length; i++) {
            for (int j = 0; j < cb.length; j++) {
             if(cb[i][j]==0){
                 cnt++;
             }
            }
        }
        if(cnt==0){
            return true;
        }
        return false;
    }
    public static void afterDraw(Stage stage,Scene play_scene,Chessboard cb,ToggleButton button2){
        Text congratulation = new Text("The Game is draw!!");
        congratulation.setFont(new Font("Ink Free",80));
        Button button=new Button("play again");
        button.setPrefSize(200,50);
        //按钮事件监听连接
        button.setOnAction(event->{
            if (!Stat.isVisible){
                button2.fire();
            }
            ReNewGame(cb);
            stage.setScene(play_scene);
        });


        BorderPane pane=new BorderPane();
        pane.setCenter(congratulation);
        HBox hBox=new HBox();
        hBox.getChildren().add(button);
        hBox.setAlignment(Pos.CENTER);
        pane.setBottom(hBox);
        pane.setStyle("-fx-background-color: pink");
        stage.setScene(new Scene(pane,1000,500));



    }

    public static StackPane getResetPane(Chessboard cb,BorderPane rootpane){
        StackPane reset=new StackPane();
        reset.setMinSize(950,950);
        Rectangle rectangle=new Rectangle(950,950,Color.GREY);
        Button button=new Button("Start");
        button.setStyle("-fx-font-size: 50");
        button.setPrefSize(400,400);
        rectangle.setOpacity(0.3);
        reset.getChildren().addAll(cb,rectangle,button);
        button.setOnAction(actionEvent -> {
            rootpane.setCenter(null);
            rootpane.setCenter(cb);
        });
        return reset;
    }
}



