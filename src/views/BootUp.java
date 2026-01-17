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



public class BootUp{
	
	private Font OpeningFont = Font.loadFont(getClass().getResourceAsStream("/fonts/The Last Of Us Extreme.ttf"), 100);
	MediaPlayer audioPlayer;
	
	
	

	
	public void display() {
		
		
		StackPane root = new StackPane();

	    //starting with a black screen.
		Rectangle background = new Rectangle();
        background.widthProperty().bind(Main.getWindow().widthProperty());
        background.heightProperty().bind(Main.getWindow().heightProperty());
        background.setFill(Color.BLACK);
        root.getChildren().add(background);
        
        
        //creating the main logo
        VBox logo = new VBox();
		logo.setSpacing(-28);
		logo.setAlignment(Pos.CENTER);
		
		
		Font font = Font.loadFont(getClass().getResourceAsStream("/fonts/The Last Of Us Extreme.ttf"), 100); //adding font and size
		

        Text text1 = new Text("THE");
        Text text2 = new Text("LAST");
        Text text3 = new Text("OF US");
        Text text4 = new Text("LEGACY");
              
        VBox.setMargin(text1, new Insets(0, 0, 0, 0));
        VBox.setMargin(text2, new Insets(0, 0, 0, 30));
        VBox.setMargin(text3, new Insets(0, 0, 0, 48));
        VBox.setMargin(text4, new Insets(0, 0, 0, 97));

        text1.setFont(font);
        text2.setFont(font);
        text3.setFont(font);
        text4.setFont(font);
        
        text1.setFill(Color.WHITE);
        text2.setFill(Color.WHITE);
        text3.setFill(Color.WHITE);
        text4.setFill(Color.DARKGOLDENROD);

        logo.getChildren().addAll(text1,text2,text3,text4);    
        
        //adding the logo to the root
        root.getChildren().add(logo);
     
        //creating fade animations
        FadeTransition fadeLogoIn = Main.fadeIn(logo,4);     
        FadeTransition fadeLogoOut = Main.fadeOut(logo,4);
        
        //Transitioning to Main Menu
        fadeLogoIn.setOnFinished(e -> {
        	fadeLogoOut.play();
        	fadeLogoOut.setOnFinished(e1 ->  {
        		//black screen
        		StackPane root2 = new StackPane();
        		
        	    
        		Rectangle background2 = new Rectangle();
        	    background2.widthProperty().bind(Main.getWindow().widthProperty());
        	    background2.heightProperty().bind(Main.getWindow().heightProperty());
        	    background2.setFill(Color.BLACK);

        	    root2.getChildren().add(background2);
        			
        	    //import the song
        		File song = new File("(Audio) Main Menu.m4a");
        		Media audio = new Media(song.toURI().toString());


        	    // Create a MediaPlayer to control the playback
        	    audioPlayer = new MediaPlayer(audio);
        	    audioPlayer.setAutoPlay(true);
        	    audioPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        	    
        	    
        	     //import the video
        		 File file = new File("MainMenu.mp4");
        		 Media media = new Media(file.toURI().toString());
        		 
        	     // Create a MediaPlayer to control the playback
        	     MediaPlayer player = new MediaPlayer(media);
        	     player.setAutoPlay(true);
        	     player.setCycleCount(MediaPlayer.INDEFINITE);
        	     
        	     
        	     
        	     // Create a MediaView to display the video
        	     MediaView mediaView = new MediaView(player);
        	     mediaView.setPreserveRatio(false); // Disable preserving the aspect ratio
        	     mediaView.fitWidthProperty().bind(Main.getWindow().widthProperty());
        	     mediaView.fitHeightProperty().bind(Main.getWindow().heightProperty());
        	     
        	     FadeTransition fadeMediaIn = Main.fadeIn(mediaView,4);
        	     
        	     //adding the video to a layout
        	     mediaView.toFront();
        	     root2.getChildren().add(mediaView);
        	     
        	     fadeMediaIn.setOnFinished(e2->{  
        	    	 Scene scene = new Scene(root2);
        		     scene.setOnKeyPressed(e3 -> {
        		    	 	
        		             player.stop();
        		             new MainMenu().display();        		       
        		     });
        		     Main.getWindow().setScene(scene);
        	     });
        	     
        	    fadeMediaIn.play();        	    
        		audioPlayer.play();
        		player.play();
        		new MainMenu().display();
        	});
        });
        
        
        fadeLogoIn.play();
        
        //setting the scene and showing the window
        Scene scene2 = new Scene(root);
        Main.getWindow().setScene(scene2);
        Main.getWindow().show();
		
	}

	
	

	

}
