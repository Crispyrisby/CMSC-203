import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed.  
 * Before beginning to implement, design the structure of your GUI in order to 
 * understand what panels go inside which ones, and what buttons or other components
 * go in which panels.  
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	//student Task #2:
	//  declare five buttons, a label, and a textfield
	private Button helloB, howdyB, chineseB, clearB, exitB;
	private Label feedbackL;
	private TextField textfield;
	//  declare two HBoxes
	private HBox hBox1, hBox2;
	
	//student Task #4:
	private DataManager dataM; //  declare an instance of DataManager
	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following 
	 * statements appear.
	 */
	FXMainPane() {
		//student Task #2:
		//  instantiate the buttons, label, and textfield
		helloB =  new Button("Hello");
		howdyB =  new Button("Howdy");
		chineseB =  new Button("Chinese");
		clearB =  new Button("Clear");
		exitB =  new Button("Exit");
		
		feedbackL = new Label("Feedback: ");
		textfield =  new TextField();
		//  instantiate the HBoxes
		hBox1 = new HBox();
		hBox2 = new HBox();
		// button activation
		helloB.setOnAction(new ButtonHandler());
		howdyB.setOnAction(new ButtonHandler());
		chineseB.setOnAction(new ButtonHandler());
		clearB.setOnAction(new ButtonHandler());
		exitB.setOnAction(new ButtonHandler());

		
		//student Task #4:
		dataM = new DataManager();//  instantiate the DataManager instance
		//  set margins and set alignment of the components
		HBox.setMargin(helloB, new Insets(10));
		HBox.setMargin(howdyB, new Insets(10));
		HBox.setMargin(chineseB, new Insets(10));
		HBox.setMargin(clearB, new Insets(10));
		HBox.setMargin(exitB, new Insets(10));
		
		hBox1.setAlignment(Pos.CENTER);
		hBox2.setAlignment(Pos.CENTER);
		
		//student Task #3:
		//  add the label and textfield to one of the HBoxes
		hBox1.getChildren().addAll(helloB, howdyB, chineseB, clearB, exitB);
		//  add the buttons to the other HBox
		hBox2.getChildren().addAll(feedbackL,textfield);
		//  add the HBoxes to this FXMainPanel (a VBox)
		this.getChildren().addAll(hBox1, hBox2);
	}
	
	//Task #4:
	//  create a private inner class to handle the button clicks
	private class ButtonHandler implements EventHandler<ActionEvent>
	{
		@Override
		
		public void handle(ActionEvent event)
		{
			Object source = event.getTarget();
			if(source == helloB)
			{
				textfield.setText(dataM.getHello());
			}
			else if(source==howdyB)
			{
				textfield.setText(dataM.getHowdy());
			}
			else if(source==chineseB)
			{
				textfield.setText(dataM.getChinese());
			}
			else if(source==clearB)
			{
				textfield.setText("");
			}
			else if(source==exitB)
			{
				Platform.exit();
				System.exit(0);
			}
		}
	}
}
	
