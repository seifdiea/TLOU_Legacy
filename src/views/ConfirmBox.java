package views;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.layout.*;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.scene.shape.*;
import javafx.scene.control.*;


public class ConfirmBox {
	
	static boolean answer;
	Image GameIcon = new Image(getClass().getResource("/icons/th.jpeg").toExternalForm());
	public static boolean display(String title, String message){
		
		Stage AlertBox = new Stage();
		
		AlertBox.initModality(Modality.NONE); //sets the priority to the top AlertBox
		AlertBox.setTitle(title);
		AlertBox.setMinWidth(250);
		
		Label l1 = new Label(message);
		
		Button yes = new Button("Yes");
		Button no = new Button("No");
		
		yes.setOnAction(e -> {
			answer = true;
			AlertBox.close();
		});
		

		no.setOnAction(e -> {
			answer = false;
			AlertBox.close();
		});
		
		
		HBox layout = new HBox(10);
		layout.getChildren().addAll(l1,yes,no);
		layout.setAlignment(Pos.CENTER);
		Scene scene = new Scene(layout);
		AlertBox.setScene(scene);
		AlertBox.showAndWait();
		
		return answer;
	}
	

	
}
