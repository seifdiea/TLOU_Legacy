package views;

// NOTE FOR THE TESTNG: Please add this VM argument for the media to play; otherwise it will print something near the following form javafx.control is not found. 
//  --add-modules javafx.controls,javafx.media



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
import javafx.scene.input.KeyCombination;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.scene.shape.*;
import java.io.InputStream;


import java.io.File;
import javafx.scene.image.ImageView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;


public class Main extends Application{
	
	
	
	private static Stage window;
	private static Scene GameScreen;	
	private final Image MainScreen = new Image(getClass().getResource("/backgrounds/MainScreen.png").toExternalForm());
    private ImageView MainScreenImage= new ImageView(MainScreen);
    
    
    
    public static Stage getWindow() {
        return window;
    }
    
    
    
	@Override
	public void start(Stage stage) throws Exception{
		try {
			window = stage;
			window.setMinWidth(1920);
			window.setMinHeight(1080);
			Image GameIcon = new Image(getClass().getResource("/icons/th.jpeg").toExternalForm());
			
			
			window.setFullScreen(true);
			window.setFullScreenExitHint("");
			window.getIcons().add(GameIcon);
			window.setTitle("TLOU - LEGACY");
			window.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
			window.setOnCloseRequest(e->{e.consume(); closeProgram();});
			
			Group root = new Group();
			Scene tmp = new Scene(root,Color.BLACK);
			window.setScene(tmp);
			BootUp();
			//(new BootUp()).display();
			
			
			
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void BootUp() {
		
		StackPane root = new StackPane();

       
		Rectangle background = new Rectangle();
        background.widthProperty().bind(window.widthProperty());
        background.heightProperty().bind(window.heightProperty());
        background.setFill(Color.BLACK);
        root.getChildren().add(background);
        
        //creating the logo TLOU
        VBox logo = new VBox();
		logo.setSpacing(-28);
		logo.setAlignment(Pos.CENTER);
		
		
			
		
		Font font = Font.loadFont(getClass().getResourceAsStream("/fonts/The Last Of Us Extreme.ttf"), 100); //adding font and size
		Font font2 = Font.loadFont(getClass().getResourceAsStream("/fonts/The Last Of Us Extreme.ttf"), 100);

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
        text4.setFont(font2);
        
        text1.setFill(Color.WHITE);
        text2.setFill(Color.WHITE);
        text3.setFill(Color.WHITE);
        text4.setFill(Color.DARKGOLDENROD);

        logo.getChildren().addAll(text1,text2,text3,text4);    
        root.getChildren().add(logo);
     
        FadeTransition fadeLogoIn = fadeIn(logo,4);
        FadeTransition fadeLogoOut = fadeOut(logo,4);

        fadeLogoIn.setOnFinished(e -> {
        	fadeLogoOut.play();
        	fadeLogoOut.setOnFinished(e1 -> MainMenu());
        });
        

        fadeLogoIn.play();
        
        Scene scene = new Scene(root);
        window.setScene(scene);
        window.show();
		
	}
	
	private void MainMenu() {
	
	StackPane root = new StackPane();
	
    Font fontMenu = Font.loadFont(getClass().getResourceAsStream("/fonts/D-DIN.otf"), 30);
	
	Rectangle background = new Rectangle();
    background.widthProperty().bind(window.widthProperty());
    background.heightProperty().bind(window.heightProperty());
    background.setFill(Color.BLACK);

    root.getChildren().add(background);
		
    
	 File song = new File("(Audio) Main Menu.m4a");
	 Media audio = new Media(song.toURI().toString());


    // Create a MediaPlayer to control the playback
    MediaPlayer audioPlayer = new MediaPlayer(audio);
    audioPlayer.setAutoPlay(true);
    audioPlayer.setCycleCount(MediaPlayer.INDEFINITE);
    audioPlayer.play();
    
    
	 File file = new File("MainMenu.mp4");
	 Media media = new Media(file.toURI().toString());
     // Create a MediaPlayer to control the playback
     MediaPlayer player = new MediaPlayer(media);
     player.setAutoPlay(true);
     player.setCycleCount(MediaPlayer.INDEFINITE);
     
     
     
     // Create a MediaView to display the video
     MediaView mediaView = new MediaView(player);
     mediaView.setPreserveRatio(false); // Disable preserving the aspect ratio
     mediaView.fitWidthProperty().bind(window.widthProperty());
     mediaView.fitHeightProperty().bind(window.heightProperty());
     
     FadeTransition fadeMediaIn = fadeIn(mediaView,4);
     
     root.getChildren().add(mediaView);
     
     Scene scene = new Scene(root,1920,1080); // NEEDS TO BE CHANGED (MINIMIZING THE SCREEN)
     
     
     
     fadeMediaIn.setOnFinished(e2->{
	    scene.setOnKeyPressed(e -> {
	         
	             player.stop();
	             window.setFullScreen(true);
	             window.setScene(MainMenuSetup());
	             window.setFullScreen(true);
	         
	     });
     });
     
     //audioPlayer.play();
     fadeMediaIn.play();
     player.play();
     
     
     window.setScene(scene);
     window.setFullScreen(true);
     
     
     
     
     window.show();
		
     
	}
	
	public static FadeTransition fadeIn(Node n,double d){
		FadeTransition fade = new FadeTransition(Duration.seconds(d));
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.setNode(n);
        return fade;
        
	}
	
	public static FadeTransition fadeOut(Node n,double d){
		FadeTransition fade = new FadeTransition(Duration.seconds(d));
        fade.setFromValue(1);
        fade.setToValue(0);
        fade.setNode(n);
        return fade;
        
	}
	
	private void closeProgram() {
		Boolean answer = ConfirmBox.display("TLOU - LEGACY", "Do you want to exit the game?");
		if(answer)
			window.close();
	}
	
	static String helpText() {
		
		
		return "Intro\r\n"
				+ "The Last of Us: Legacy is a single player survival game set in a zombie apocalyptic world.\r\n"
				+ "The game is conducted in a turn based manner, in which each player character receives a specific\r\n"
				+ "number of action points per turn, which they can use to move, attack or cure zombies, or use\r\n"
				+ "special actions.\r\n"
				+ "The player starts the game controlling only one hero, but can gain additional heroes by curing\r\n"
				+ "zombies. The objective of the game for the player is to survive as long as it takes in order to\r\n"
				+ "cure a sufficient number of zombies enough to build a community to survive the apocalypse.\r\n\n"
				+"Characters\r\n"
				+ "Characters in the game are split into Heroes or Zombies.\r\n\n"
				+ "Heroes\r\n"
				+ "Heroes are the types of characters that the player can control. There are several types of heroes\r\n"
				+ "available in the game, each one provides different assets for the player in order to win the game.\r\n"
				+ "Any character; Zombie or Hero, has an initial amount of health that decreases whenever they\r\n"
				+ "are attacked. If the character’s health ever reaches 0 they are killed and removed from the\r\n"
				+ "game.\r\n"
				+ "Considering that the aim of the game is to build a large enough community to survive the\r\n"
				+ "apocalypse thus the player must try to maintain and protect their heroes at all costs, as well as\r\n"
				+ "try to expand their available pool of heroes.\r\n"
				+ "Each hero type has a unique action they can add to the player’s team:\r\n"
				+ "  • Explorer: Allows the player to be able to see the entirety of the map for 1 turn whenever\r\n"
				+ "    a supply is used.\r\n"
				+ "  • Medic: Can heal and restore health to other heroes or themselves, each process of healing\r\n"
				+ "    uses 1 supply.\r\n"
				+ "  • Fighter: Can attack as many times in a turn without costing action points, for 1 turn\r\n"
				+ "    whenever a supply is used.\r\n"
				+ "Possible actions that can be done by a character:\r\n"
				+ "  • Move\r\n"
				+ "  • Attack a zombie\r\n"
				+ "  • Cure a zombie\r\n"
				+ "  • Use their class dependant unique action\r\n\n"
				+ "Zombies\r\n"
				+ "Zombies are the types of characters that threaten the player during the game. Zombies cannot\r\n"
				+ "be controlled, however they can be cured or attacked. Each time a zombie is killed another\r\n"
				+ "zombie will spawn somewhere on the map. In addition to extra zombies spawning every time\r\n"
				+ "the player ends a turn.\r\n"
				+ "Whenever a zombie is cured an extra hero will take its place and be available for the player to\r\n"
				+ "use in future turns.\r\n\n"
				+ "Collectibles\r\n"
				+ "Collectibles are scattered objects across the map that can help the player survive and advance\r\n"
				+ "in the game. Each collectible is only usable once, and after that is discarded from the hero’s\r\n"
				+ "inventory and cannot be reused.\r\n"
				+ "  • Vaccines: Vaccines are an integral and important part of the game. As the player can\r\n"
				+ "only win the game once all vaccines have been collected and used. Vaccines are also the\r\n"
				+ "only means through which players can cure zombies and recruit new heroes."
				+ "  • Supplies: Supplies are the other type of collectible available in the game. Supplies\r\n"
				+ "enable the carrying hero to use their special action.\r\n\n"
				+ "Gameplay Flow\r\n"
				+ "The player starts off in a 15x15 grid map with just one hero and 10 zombies. The player can\r\n"
				+ "only see the directly adjacent cells next to their pool of heroes. The player then keeps taking\r\n"
				+ "his turn trying to collect vaccines, and cure or kill zombies. The game ends when the player\r\n"
				+ "has collected and used all vaccines or when all heroes have been overwhelmed and defeated by\r\n"
				+ "the zombies.\r\n"
				+ "The player only wins if he has successfully collected and used all vaccines and has 5 or more\r\n"
				+ "heroes alive."
				;
		
		
	}
	
	private Scene MainMenuSetup() {
		Font fontMenu = Font.loadFont(getClass().getResourceAsStream("/fonts/D-DIN.otf"), 30);
		Button startGame = new Button("START GAME");
	     startGame.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	     startGame.setFont(fontMenu);
	     
	     Button help = new Button("HELP");
	     help.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	     help.setFont(fontMenu);
	     
	     Button quitGame = new Button("EXIT TO DESKTOP");
	     quitGame.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	     quitGame.setFont(fontMenu);
	     
	     
	     
	     
	     BorderPane MainBackground = new BorderPane();
	     
	     
	     VBox buttons = new VBox();
		 buttons.setAlignment(Pos.CENTER);
		 buttons.toFront();	

	     VBox.setMargin(startGame, new Insets(0, 0, 0, 93));
	     VBox.setMargin(help, new Insets(0, 0, 0, 0));
	     VBox.setMargin(quitGame, new Insets(0, 0, 250, 152));
	     
	     buttons.getChildren().addAll(startGame,help,quitGame);
	     
	     MainBackground.getChildren().add(MainScreenImage);
	     MainBackground.setLeft(buttons);

	     
	     
	     quitGame.setOnAction(eQ ->{
	    	 closeProgram();
	     });
	     
	     startGame.setOnAction(e->{
	    	 
	    	 window.setScene(GameScreen);
	    	 
	    	 
	     });
	     
	     
	     help.setOnAction(e->{
	    	 
	    	window.setScene(helpSceneSetup());
	    	window.setFullScreen(true);
	    	window.show();
	     });
	     
	     return new Scene(MainBackground);
	     
	}
	
	private Scene helpSceneSetup() {
		
		Font fontMenu = Font.loadFont(getClass().getResourceAsStream("/fonts/D-DIN.otf"), 30);
		
		BorderPane helpBackground = new BorderPane();
    	Font fontHelpMenu = Font.loadFont(getClass().getResourceAsStream("/fonts/D-DIN.otf"), 10);
    	
    	TextArea helpText = new TextArea(helpText());
    	helpText.setFont(fontHelpMenu);
    	helpText.setWrapText(true);
    	helpText.setStyle("-fx-text-fill: #90A17D;-fx-background-color: transparent;-fx-control-inner-background: transparent;");
    	ScrollPane sp = new ScrollPane(helpText);
    	sp.setStyle("-fx-background-color: transparent;");
    	
    	VBox  helperV = new VBox();
    	helperV.setPadding(new Insets(20, 0, 0, 20));
    	
    	Button backToMain = new Button("BACK");
	    backToMain.setStyle("-fx-background-color: transparent; -fx-text-fill: #90A17D");
	    backToMain.setFont(fontMenu);
	     
    	helpBackground.getChildren().add(MainScreenImage);
    	helperV.getChildren().add(backToMain);
    	//helpBackground.setCenter(sp);
    	helpBackground.setLeft(helperV);
    	
    	backToMain.toFront();
    	
    	backToMain.setOnAction(e ->{
       	 /*
       	 FadeTransition fadeBackOut = fadeOut(backToMain,3);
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
       	 
       	 
       	 window.setScene(MainMenuSetup());
       	 window.setFullScreen(true);
       	 //window.show();
        });
    	
    	return new Scene(helpBackground);
    	
    	
	}
	
	
	
	public static void main(String[] args) {
		launch(args);
	}

}
