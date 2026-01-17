package views;


import javafx.application.Application;
import javafx.stage.Stage;
import java.awt.event.ActionEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.layout.*;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.scene.shape.*;
import java.io.InputStream;
import java.io.File;
import javafx.scene.image.ImageView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;

public class MainMenu {
	
	private static Scene GameScreen;	
	private final Image MainScreen = new Image(getClass().getResource("/backgrounds/MainScreen.png").toExternalForm());
    private ImageView MainScreenImage= new ImageView(MainScreen);
	
	public void display() {
		
		
		Font fontMenu = Font.loadFont(getClass().getResourceAsStream("/fonts/D-DIN.otf"), 30);
		
		/*
		//black screen
		StackPane root = new StackPane();
		
	    
		Rectangle background = new Rectangle();
	    background.widthProperty().bind(Main.getWindow().widthProperty());
	    background.heightProperty().bind(Main.getWindow().heightProperty());
	    background.setFill(Color.BLACK);

	    root.getChildren().add(background);
			
	    //import the song
		File song = new File("(Audio) Main Menu.m4a");
		Media audio = new Media(song.toURI().toString());


	    // Create a MediaPlayer to control the playback
	    MediaPlayer audioPlayer = new MediaPlayer(audio);
	    audioPlayer.setAutoPlay(true);
	    audioPlayer.setCycleCount(MediaPlayer.INDEFINITE);
	    
	    
	     //import the video
		 File file = new File("MainMenu.mp4");
		 Media media = new Media(file.toURI().toString());
		 
	     // Create a MediaPlayer to control the playback
	     MediaPlayer player = new MediaPlayer(media);
	     player.setAutoPlay(true);
	     
	     
	     
	     // Create a MediaView to display the video
	     MediaView mediaView = new MediaView(player);
	     mediaView.setPreserveRatio(false); // Disable preserving the aspect ratio
	     mediaView.fitWidthProperty().bind(Main.getWindow().widthProperty());
	     mediaView.fitHeightProperty().bind(Main.getWindow().heightProperty());
	     
	     FadeTransition fadeMediaIn = Main.fadeIn(mediaView,4);
	     
	     //adding the video to a layout
	     root.getChildren().add(mediaView);
	     */
	     
	     //creating MainMenu
	     Button startGame = new Button("START GAME");
	     startGame.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	     startGame.setFont(fontMenu);
	     
	     Button help = new Button("HELP");
	     help.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	     help.setFont(fontMenu);
	     
	     Button quitGame = new Button("EXIT TO DESKTOP");
	     quitGame.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	     quitGame.setFont(fontMenu);
	     
	     
	     Button backToMain = new Button("<- BACK");
	     //backToMain.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	     backToMain.setFont(fontMenu);
	     
	      // NEEDS TO BE CHANGED (MINIMIZING THE SCREEN)
	     
	     //creating VBox to accommodate buttons
	     VBox buttons = new VBox();
		 buttons.setAlignment(Pos.CENTER);
		 buttons.toFront();	

	     VBox.setMargin(startGame, new Insets(0, 0, 0, 93));
	     VBox.setMargin(help, new Insets(0, 0, 0, 0));
	     VBox.setMargin(quitGame, new Insets(0, 0, 250, 152));
	     
	     buttons.getChildren().addAll(startGame,help,quitGame);
	     
	     //creating the scene
	     BorderPane MainBackground = new BorderPane();
	     MainBackground.getChildren().add(MainScreenImage);
	     MainBackground.setLeft(buttons);

	     Scene backgroundScene = new Scene(MainBackground);
	     ////////////////////////////////////////////
	     /*
	     fadeMediaIn.setOnFinished(e2->{
		     
		    
		     scene.setOnKeyPressed(e -> {
		         
		             player.stop();
		             Main.getWindow().setScene(backgroundScene);
		         
		     });
	     });*/
	     
	     startGame.setOnAction(e->{
	    	 
	    	 //BootUp.audioPlayer.stop();
	    	 Main.getWindow().setScene(GameScreen);
	    	 
	    	 
	     });
	     
	     
	     help.setOnAction(e->{
	    	 
	    	BorderPane helpBackground = new BorderPane();
	    	Scene helpScene = new Scene(helpBackground);
	    	Font fontHelpMenu = Font.loadFont(getClass().getResourceAsStream("/fonts/D-DIN.otf"), 10);
	    	
	    	TextArea helpText = new TextArea(Main.helpText());
	    	helpText.setFont(fontHelpMenu);
	    	helpText.setWrapText(true);
	    	helpText.setStyle("-fx-text-fill: #90A17D;-fx-background-color: transparent;-fx-control-inner-background: transparent;");
	    	ScrollPane sp = new ScrollPane(helpText);
	    	sp.setStyle("-fx-background-color: transparent;");
	    	
	    	VBox  helperV = new VBox();
	    	
	    	
	    	helpBackground.getChildren().add(MainScreenImage);
	    	helperV.getChildren().add(backToMain);
	    	//helpBackground.setCenter(sp);
	    	helpBackground.setLeft(helperV);
	    	
	    	backToMain.toFront();
	    	
	    	Main.getWindow().setScene(helpScene);
	     
	     });
	     
	     backToMain.setOnAction(e ->{
	    	 /*
	    	 FadeTransition fadeBackOut = Main.fadeOut(backToMain,3);
	    	 //Scene backgroundScene2 = new Scene(MainBackground);
	    	 
	    	 BorderPane MainBackground2 = new BorderPane();
	    	 
	    	 VBox buttons2 = new VBox();
			 buttons2.setAlignment(Pos.CENTER);
			

		     VBox.setMargin(startGame, new Insets(0, 0, 0, 93));
		     VBox.setMargin(help, new Insets(0, 0, 0, 0));
		     VBox.setMargin(quitGame, new Insets(0, 0, 250, 152));
		     
		     
		     MainBackground2.getChildren().add(MainScreenImage);
		     MainBackground2.setLeft(buttons);
		
		     Scene backgroundScene2 = new Scene(MainBackground2);

	    	 */
	    	 
	    	 
	    	 Main.getWindow().setScene(backgroundScene);
	    	 
	     });
	     
	    
	     
	     
	     Main.getWindow().setScene(backgroundScene);
	     Main.getWindow().show();
	     
	     
			
		
	}
	

	
	
}
