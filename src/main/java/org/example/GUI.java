package org.example;

import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javax.naming.Binding;

public class GUI extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        //create pieces
        Pieces white_pieces=new Pieces();
        Pieces black_pieces=new Pieces();
        //create an instance for Stat Class
        Stat stat=new Stat();
        //create chess board
        Chessboard cb=new Chessboard(stat.chessboard_w,stat.chessboard_w);
        cb.draw();
        //create a root pane
        BorderPane rootpane=new BorderPane();



        //create a function pane
        //whole function list
        VBox vBox=new VBox();
        vBox.setPrefWidth(400);
        //for undo and redo
        HBox hBox1=new HBox();
        hBox1.setPrefWidth(400);
        //for blindfold chess
        HBox hBox2=new HBox();
        hBox2.setPrefWidth(400);
        HBox hBox3=new HBox();
        hBox3.setPrefWidth(400);
        //for current players
        HBox hBox4=new HBox();
        hBox4.setPrefWidth(400);
        //for game settings
        GridPane gameSettings=new GridPane();
        gameSettings.setPrefWidth(400);
        //for menu
        HBox hBox5=new HBox();
        hBox5.setPrefWidth(400);
        //for sum and give up
        HBox hBox6=new HBox();
        hBox5.setPrefWidth(400);




        //creat controls or region
        //button
        Font font=Font.font("Ink Free", FontWeight.BOLD,20);
        Button button=new Button("Undo");
        button.setPrefSize(120,20);
        button.setFont(font);
        ToggleButton button2=new ToggleButton("Blindfold");
        button2.setPrefSize(120,20);
        button2.setFont(font);
        Button button3=new Button("Redo");
        button3.setPrefSize(120,20);
        button3.setFont(font);
        MenuButton menu=new MenuButton("Menu");
        menu.setFont(font);
        MenuItem reset=new MenuItem("Pause");
        MenuItem replay=new MenuItem("New Game");
        MenuItem exit=new MenuItem("Exit");
        menu.setPrefSize(120,20);
        menu.getItems().addAll(reset,replay,exit);
        ToggleButton view=new ToggleButton("View");
        view.setPrefSize(120,20);
        view.setFont(font);
        Button draw=new Button("To Draw");
        Button lose=new Button("Give UP");
        draw.setFont(font);
        lose.setFont(font);
        draw.setPrefSize(120,20);
        lose.setPrefSize(120,20);



        //text
        Text leftWhitePeek=new Text("White peek time:");
        leftWhitePeek.setFont(font);
        Label leftWhitePeekNum=new Label();
        leftWhitePeekNum.textProperty().bind(Bindings.convert(Stat.white_peektime));
        leftWhitePeekNum.setTextFill(Color.GREY);
        leftWhitePeekNum.setFont(font);
        Text leftBlackPeek=new Text("Black peek time:");
        leftBlackPeek.setFont(font);
        Label leftBlackPeekNum=new Label();
        leftBlackPeekNum.textProperty().bind(Bindings.convert(Stat.black_peektime));
        leftBlackPeekNum.setTextFill(Color.GREY);
        leftBlackPeekNum.setFont(font);
        Text time=new Text("TIME: ");
        time.setFont(font);
        Label timer=new Label();
        timer.setFont(font);
        Timeline timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);
        Text broadSize=new Text("Size: ");
        broadSize.setFont(font);
        Label size=new Label(Stat.row+" * "+Stat.col);
        size.setFont(font);
        Text currentPiece=new Text("Current Piece: ");
        currentPiece.setFont(font);
        Text player1=new Text("Player 1 : BLACK  ");
        player1.setFont(font);
        Text player2=new Text("Player 2 : WHITE  ");
        player2.setFont(font);
        Text totalmoves=new Text("Total moves : ");
        totalmoves.setFont(font);
        Label totalMoves=new Label();
        totalMoves.textProperty().bind((Bindings.convert(Stat.black_pieces_num.add(Stat.white_pieces_num))));
        totalMoves.setTextFill(Color.GREY);
        totalmoves.setFont(font);
        Text blackmoves=new Text("Player1 moves : ");
        blackmoves.setFont(font);
        Label blackMoves=new Label();
        blackMoves.textProperty().bind((Bindings.convert(Stat.black_pieces_num)));
        blackMoves.setTextFill(Color.GREY);
        blackmoves.setFont(font);
        Text whitemoves=new Text("Player2 moves : ");
        whitemoves.setFont(font);
        Label whiteMoves=new Label();
        whiteMoves.textProperty().bind((Bindings.convert(Stat.white_pieces_num)));
        whiteMoves.setTextFill(Color.GREY);
         whitemoves.setFont(font);

        //other
        Region region=new Region();
        region.setPrefWidth(70);
        Region region1=new Region();
        region1.setPrefHeight(160);
        Region region3=new Region();
        region3.setPrefWidth(70);
        Circle whiteSingle=new Circle(5);
        Circle blackSingle=new Circle(5);
        Circle whitePieceSample=new Circle(20);
        Circle blackPieceSample=new Circle(20);
        Circle whitePieceSample2=new Circle(20);
        Circle blackPieceSample2=new Circle(20);
        Circle currentPlayerIs= new Circle(20);
        currentPlayerIs.setStroke(Color.BLACK);

        whitePieceSample.setFill(Color.WHITE);
        blackPieceSample.setFill(Color.BLACK);
        whitePieceSample.setStroke(Color.BLACK);
        blackPieceSample.setStroke(Color.GRAY);
        whitePieceSample2.setFill(Color.WHITE);
        blackPieceSample2.setFill(Color.BLACK);
        whitePieceSample2.setStroke(Color.BLACK);
        blackPieceSample2.setStroke(Color.GRAY);
        whiteSingle.setStroke(Color.BLACK);
        blackSingle.setStroke(Color.BLACK);
        whiteSingle.fillProperty().bind(Bindings.when(Bindings.equal(Pieces.pieceType,1)).then(Color.GREEN).otherwise(Color.GREY));
        blackSingle.fillProperty().bind(Bindings.when(Bindings.equal(Pieces.pieceType,2)).then(Color.GREEN).otherwise(Color.GREY));
        currentPlayerIs.fillProperty().bind(Bindings.when(Bindings.equal(Pieces.pieceType,2)).then(Color.BLACK).otherwise(Color.WHITE));



        //put controls in to pane(layouts)
        vBox.getChildren().addAll(hBox5,gameSettings,region1,hBox6,hBox1,hBox2,hBox3,hBox4);
        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(20);
//        vBox.setStyle("-fx-background-color: ");
        rootpane.setRight(vBox);

        hBox1.getChildren().addAll(button,button3);

        hBox2.getChildren().addAll(button2,view);
        hBox3.getChildren().addAll(leftBlackPeek,leftBlackPeekNum,region3,leftWhitePeek,leftWhitePeekNum);

        hBox4.getChildren().addAll(blackSingle,blackPieceSample,region,whiteSingle,whitePieceSample);
        hBox5.getChildren().addAll(menu);
        hBox6.getChildren().addAll(draw,lose);

        gameSettings.addRow(0,time,timer);
        gameSettings.addRow(1,broadSize,size);
        gameSettings.addRow(2,currentPiece,currentPlayerIs);
        gameSettings.addRow(3,player1,blackPieceSample2);
        gameSettings.addRow(4,player2,whitePieceSample2);
        gameSettings.addRow(5,totalmoves,totalMoves);
        gameSettings.addRow(6,blackmoves,blackMoves);
        gameSettings.addRow(7,whitemoves,whiteMoves);

        hBox1.setAlignment(Pos.CENTER);
        hBox2.setAlignment(Pos.CENTER);
        hBox3.setAlignment(Pos.CENTER);
        hBox4.setAlignment(Pos.CENTER);
        hBox5.setAlignment(Pos.CENTER);
        hBox6.setAlignment(Pos.CENTER);
        gameSettings.setAlignment(Pos.CENTER);
        gameSettings.setVgap(20);


        //





        rootpane.setCenter(cb);
        Scene play_scene=new Scene(rootpane);
        stage.setScene(play_scene);
        //listen for event
        Gamefuction.ListenForMouseEvent(stage,play_scene,cb,button2,view);
        Gamefuction.ListenForFunction(stage,play_scene,rootpane,cb,button,button2,button3,replay,reset,exit,view,timer,timeline,draw,lose);

        stage.setTitle("Gomoku");
        stage.show();
    }
}
