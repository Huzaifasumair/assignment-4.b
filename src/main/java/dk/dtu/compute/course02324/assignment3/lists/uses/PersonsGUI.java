package dk.dtu.compute.course02324.assignment3.lists.uses;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * A GUI element that is allows the user to interact and
 * change a list of persons.
 *
 * @author Ekkart Kindler, ekki@dtu.dk
 */
public class PersonsGUI extends GridPane {

    /**
     * The list of persons to be maintained in this GUI.
     */
    final private List<Person> persons;

    private GridPane personsPane;

    private int weightCount = 1;

    private TextArea textAreaExceptions;

    private Label averageWeight;
    private Label mostName;
    private Label minAgeLabel;
    private Label maxAgeLabel;


    /**
     * Constructor which sets up the GUI attached a list of persons.
     *
     * @param persons the list of persons which is to be maintained in
     *                this GUI component; it must not be <code>null</code>
     */
    public PersonsGUI(@NotNull List<Person> persons) {
        this.persons = persons;

        this.setVgap(5.0);
        this.setHgap(5.0);

        averageWeight = new Label("Average weight: <none>");
        mostName = new Label("Most occurring name: <none>");
        minAgeLabel = new Label("Min age: <none>");
        maxAgeLabel = new Label("Max age: <none>");


        // text filed for user entering a name
        TextField namefield = new TextField();
        namefield.setPrefColumnCount(5);
        namefield.setText("name");

        // TODO for all buttons installed below, the actions need to properly
        //      handle (catch) exceptions, and it would be nice if the GUI
        //      could also show the exceptions thrown by user actions on
        //      button pressed (cf. Assignment 2).

        // button for adding a new person to the list (based on
        // the name in the text field (the weight is just incrementing)
        // TODO a text field for the weight could be added to this GUI 3.c

        // text filed for user entering a weight
        TextField weightField = new TextField();
        weightField.setPrefColumnCount(5);
        weightField.setText("weight");

        // text filed for user entering an index
        TextField indexField = new TextField();
        indexField.setPrefColumnCount(5); //Make this text field wide enough for about 5 characters.
        indexField.setText("index"); // this puts the word "" inside the text field

        // text field for user entering age
        TextField ageField = new TextField();
        ageField.setPrefColumnCount(5);
        ageField.setText("age");


        // button for adding a new person to the list based on
        // the name and weight in the text field
        Button addButton = new Button("Add at the end of the List");
        addButton.setOnAction(
                e -> {
                    // making the string into double in case a double value is typed
                    try {
                        String name = namefield.getText();
                        String weightText = weightField.getText();

                        double weight = Double.parseDouble(weightText);

                        int age = Integer.parseInt(ageField.getText());

                        Person person = new Person(name, weight, age);
                        persons.add(person); //

                    } catch (NumberFormatException ex) {
                        textAreaExceptions.appendText("Weight must be a number and age must be an integer\n");
                    } catch (IllegalArgumentException ex) {
                        textAreaExceptions.appendText(ex.getMessage() + "\n");
                    }

                    update();
                });

        // button for adding a new person to the list (based on
        // the name and index in the text field
        Button addAtIndexButton = new Button("Add at index");
        addAtIndexButton.setOnAction(
                e ->{

                    try {
                        String name = namefield.getText();
                        double weight = Double.parseDouble(weightField.getText());
                        int index = Integer.parseInt(indexField.getText());
                        int age = Integer.parseInt(ageField.getText());

                        Person person = new Person(name, weight, age);

                        persons.add(index, person);

                    } catch (NumberFormatException ex) {
                        textAreaExceptions.appendText("Index must be an int and weight must be a number\n");
                    } catch (IndexOutOfBoundsException ex) {
                        textAreaExceptions.appendText("Index out of bounds\n");
                    } catch (IllegalArgumentException ex) {
                        textAreaExceptions.appendText(ex.getMessage() + "\n");
                    }

                    update();
                });



        // 1️⃣ Compare names
        // 2️⃣ If names are equal → compare weight
        // Comparator<Person> comparator = Comparator.comparing((Person p) -> p.name).
                // thenComparingDouble(p -> p.weight).thenComparingInt(p -> p.getAge());

        // button for sorting the list (according to the order of Persons,
        // which implement the interface Comparable, which is converted
        // to a Comparator by the GenericComparator above)
        Button sortButton = new Button("Sort");
        sortButton.setOnAction(
                e -> {
                    try {
                        persons.sort(null);
                    }catch (UnsupportedOperationException a){
                        textAreaExceptions.appendText(a.getMessage() + "\n");
                    }
                    // makes sure that the GUI is updated accordingly
                    update();
                });

        // button for clearing the list
        Button clearButton = new Button("Clear");
        clearButton.setOnAction(
                e -> {
                    persons.clear();
                    textAreaExceptions.clear();

                    // makes sure that the GUI is updated accordingly
                    update();
                });

        Button timePassButton = new Button("Time pass");
        timePassButton.setOnAction(
                e ->{
                    persons.forEach(person -> {
                        person.setAge(person.getAge() + 1);
                        if (person.getAge() > 30) {
                        person.setWeight(person.getWeight() * 1.08);
                        }
                        persons.removeIf(p -> p.getAge() >=99);
                        update();
                    });
                }
        );

        Label nameLabel = new Label("Name:");
        Label weightLabel = new Label("Weight:");
        Label ageLabel = new Label("age:");

        HBox personTextInfo = new HBox(nameLabel, weightLabel, ageLabel);
        personTextInfo.setSpacing(45.0);

        HBox personInfo = new HBox(namefield, weightField, ageField);
        personInfo.setSpacing(5.0);


        HBox addAdIndexBox = new HBox(addAtIndexButton, indexField);
        addAdIndexBox.setSpacing(5.0);

        // combines the above elements into vertically arranged boxes
        // which are then added to the left column of the grid pane
        VBox actionBox = new VBox(personTextInfo, personInfo, addButton, addAdIndexBox, sortButton,
                clearButton, averageWeight, mostName, minAgeLabel, maxAgeLabel, timePassButton);
        actionBox.setSpacing(10.0);
        this.add(actionBox, 0, 0);

        // create the elements of the right column of the GUI
        // (scrollable person list) ...
        Label labelPersonsList = new Label("Persons:");

        personsPane = new GridPane();
        personsPane.setPadding(new Insets(5));
        personsPane.setHgap(5);
        personsPane.setVgap(5);

        ScrollPane scrollPane = new ScrollPane(personsPane);
        scrollPane.setMinWidth(300);
        scrollPane.setMaxWidth(300);
        scrollPane.setMinHeight(300);
        scrollPane.setMaxHeight(300);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        Label labelExceptions = new Label("Exceptions:");
        textAreaExceptions = new TextArea();
        textAreaExceptions.setWrapText(true);
        textAreaExceptions.setText("");
        textAreaExceptions.setEditable(false);
        textAreaExceptions.setScrollTop(Double.MAX_VALUE);

        ScrollPane exceptionsScrollPane = new ScrollPane(textAreaExceptions);
        exceptionsScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        exceptionsScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        // ... and adds these elements to the right-hand columns of
        // the grid pane
        VBox personsList = new VBox(labelPersonsList, scrollPane, labelExceptions, exceptionsScrollPane);
        personsList.setSpacing(5.0);
        this.add(personsList, 1, 0);

        // updates the values of the different components with the values from
        // the stack
        update();
    }

    /**
     * Updates the values of the GUI elements with the current values
     * from the list.
     */
    private void update() {
        personsPane.getChildren().clear();

        double totalWeight = 0;

        // creating a hashmap
        Map<String, Integer> nameCounts = new HashMap<>();

        // adds all persons to the list in the personsPane (with
        // a delete button in front of it)
        for (int i=0; i < persons.size(); i++) {
            Person person = persons.get(i);

            // calculates the total weight of all the persons in the list
            totalWeight += person.weight;

            // 2) Count names
            String name = person.name;
            nameCounts.put(name, nameCounts.getOrDefault(name, 0) + 1);

            Label personLabel = new Label(i + ": " + person.toString());
            Button deleteButton = new Button("Delete");
            deleteButton.setOnAction(
                    e -> {
                        persons.remove(person);
                        update();
                    }
            );
            HBox entry = new HBox(deleteButton, personLabel);
            entry.setSpacing(5.0);
            entry.setAlignment(Pos.BASELINE_LEFT);
            personsPane.add(entry, 0, i);
        }
        // If list is empty, show <none>
        if (persons.isEmpty()) {
            averageWeight.setText("Average weight: <none>");
            mostName.setText("Most occurring name: <none>");
            minAgeLabel.setText("Min age: <none>");
            maxAgeLabel.setText("Max age: <none>");
        } else {
            // Average weight
            double avgWeight = persons.stream()
                    .mapToDouble(p -> p.weight)   // take weight from each Person
                    .average()                    // average of all weights
                    .getAsDouble();               // extract the double result

            averageWeight.setText("Average weight: " + avgWeight + " kg");

            int minAge = persons.stream().mapToInt(p -> p.getAge()).min().getAsInt();
            int maxAge = persons.stream().mapToInt(p -> p.getAge()).max().getAsInt();
            // Find most frequent name
            String mostFrequent = null;
            int MaxCount = 0;

            // Iterate through the hash map to identify the name with the highest occurrence count
            for (Map.Entry<String, Integer> entry : nameCounts.entrySet()) {
                // If the current name's count exceeds the highest count found so far, update it
                if (entry.getValue() > MaxCount) {
                    MaxCount = entry.getValue();
                    mostFrequent = entry.getKey();
                }
            }
            mostName.setText("Most occurring name: " + mostFrequent + " (" + MaxCount + "x)");


            minAgeLabel.setText("Min age: " + minAge);
            maxAgeLabel.setText("Max age: " + maxAge);
        }
    }

    // TODO this GUI could be extended by some additional widgets for issuing other
    //      operations of lists. And the possibly thrown exceptions should be caught
    //      in the event handler (and possibly shown in an additional text area for
    //      exceptions; see Assignment 2).

}
