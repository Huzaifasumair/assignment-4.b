package dk.dtu.compute.course02324.assignment3.lists.uses;

// 4.2a use standard java build-in collection
import java.util.List;
import java.util.ArrayList;


import javafx.application.Application;
import javafx.scene.Scene;

import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * A simple JavaFX application with a simple GUI for manually
 * maintaining a list of Persons.
 *
 * @author Ekkart Kindler, ekki@dtu.dk
 *
 */
public class PersonsApp extends Application {

    /**
     * The stage of the GUI of this test application.
     */
    private Stage stage;

    /**
     * The pane on which the actual interaction with the
     * list of persons will be added.
     */
    private Pane root;

    /**
     * The GUI for a specific list.
     */
    private PersonsGUI personsGUI = null;

    /**
     * The method starting the application, which sets up the GUI
     * elements of this application.
     *
     * @param stage the stage for this application (provided by JavaFX)
     * @throws Exception if something should go wrong (required by super class)
     */
    @Override
    public void start(Stage stage) {

        // Store the main window (Stage) so we can control it
        this.stage = stage;

        // Create an empty list that will store all Person objects
        List<Person> list = new ArrayList<>();

        // Create the GUI component and give it the list to work with
        personsGUI = new PersonsGUI(list);

        // Create a container (like a box) that will hold the GUI
        root = new Pane();

        // Put the PersonsGUI inside the container
        root.getChildren().add(personsGUI);

        // this shows (the content inside the window)
        Scene scene = new Scene(root);

        // and we do this by Attaching the scene to the window
        stage.setScene(scene);

        // changes the text at the top of the window.
        stage.setTitle("Persons List App");

        // Prevents form resizing or dragging of the window
        stage.setResizable(false);

        // Adjust window size to fit its content
        stage.sizeToScene();

        // Finally display the window
        stage.show();
    }

    /**
     * The main method used to start the JavaFX application.
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

}
