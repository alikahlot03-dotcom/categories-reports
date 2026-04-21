/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package financtracker.reports;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author msi
 */
public class ReportsTest extends Application{
    //طبعا هاد الكلاس للتجربة (الذي يحتوي على دالة main) لازم تحذفوه 

    @Override
    public void start(Stage primaryStage) throws Exception {
         FXMLLoader loader = new FXMLLoader(
            getClass().getResource("reports.fxml")
        );

        Scene scene = new Scene(loader.load());

        primaryStage.setTitle("Reports Test");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
    }
    

