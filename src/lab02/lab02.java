package lab02;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.*;
import java.util.Random;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class lab02 extends Application{

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Java Games");
        BorderPane root = new BorderPane();
        
        //Top
        Label label1 = new Label("Random Game");
        root.setTop(label1);
        
        //Bottom
        Label label2 = new Label("Waiting");
        root.setBottom(label2);
        
        //LeftRight
        Label label3 = new Label("Testing");
        Label label4 = new Label("Testing");
        root.setRight(label3);
        root.setLeft(label4);
        
        //Center
        int rdm = (int) (Math.random() * (120 - 101 + 1) + 101);
        Label image = new Label();
        Image img = new Image("file:src/images/" + rdm + ".jpg");
        image.setGraphic(new ImageView(img));
        VBox middle = new VBox(image);
        root.setCenter(middle);
        root.setAlignment(label1, Pos.TOP_CENTER);
        root.setAlignment(label2, Pos.BOTTOM_CENTER);
        middle.setAlignment(Pos.CENTER);
        
        Scene scene = new Scene(root, 250, 300);
        stage.setScene(scene);
        stage.show();
    }
    
}
