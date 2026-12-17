package main;

//import gui.StadtfuehrungenAnwendungssystem;
import javafx.application.Application;
import javafx.stage.Stage;
import gui.*;
import gui.guiStadtfuehrung.StadtfuehrungenControl;
import gui.guiStadttourismus.StadttourismusControl;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new StadtfuehrungenControl(primaryStage);
		
		Stage fensterStadttourismus = new Stage();
		new StadttourismusControl(fensterStadttourismus);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}

// Kirchen, 44, Kirchenbesichtigungen, 9,  20261224, 20261225
