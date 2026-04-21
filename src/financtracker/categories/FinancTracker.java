/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package financtracker.categories;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author msi
 */
public class FinancTracker extends Application{
//طبعا هاد الكلاس للتجربة (الذي يحتوي على دالة main) لازم تحذفوه 
    /**
     * @param args the command line arguments
     */
  

    @Override
    public void start(Stage primaryStage) throws Exception {
       
         FXMLLoader loader = new FXMLLoader(getClass().getResource("categories.fxml"));
        Scene scene = new Scene(loader.load());

        primaryStage.setTitle("Finance Tracker");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
     public static void main(String[] args) {
        launch(args) ;
    }
}
