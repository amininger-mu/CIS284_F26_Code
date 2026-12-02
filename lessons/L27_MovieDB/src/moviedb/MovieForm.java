package moviedb;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class MovieForm extends Stage{

    // The new movie created by the user (or null if error/cancel)
    private Movie result = null;   

    // 3 Text Fields
    private TextField titleField;
    private TextField yearField;
    private TextField genreField;

    // Error Label
    private Label errorLabel;

    public MovieForm(Window owner) {
        // Set information about this form
        this.setTitle("Add Movie");
        this.initOwner(owner);
        this.initModality(Modality.WINDOW_MODAL);   // blocks the main window

        // Create the 3 parts of the root layout
        Node textFields = createTextFields();
        Node buttonRow = createButtonRow();
        errorLabel = new Label("");

        VBox root = new VBox(15, textFields, buttonRow, errorLabel);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-font-size: 24px");

        this.setScene(new Scene(root));
    }

    // Returns the Movie as created by the User (or null)
    public Movie getResult() {
        return result;
    }

    // Creates the Grid Layout containing the 3 text fields + labels
    private Node createTextFields() {

        titleField = new TextField();
        titleField.setPromptText("Title");

        yearField = new TextField();
        yearField.setPromptText("Year");

        genreField = new TextField();
        genreField.setPromptText("Genre");

        // Put 3 text fields + labels in a grid
        GridPane grid = new GridPane(10, 10);
        grid.addRow(0, new Label("Title:"), titleField);
        grid.addRow(1, new Label("Year:"),  yearField);
        grid.addRow(2, new Label("Genre:"), genreField);

        return grid;
    }

    // Creates the row of 2 buttons: Add and Cancel
    private Node createButtonRow() {
        // Put two buttons in another row
        Button addBtn = new Button("Add");
        addBtn.setOnAction(this::createMovie);

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setOnAction(e -> close());

        HBox buttons = new HBox(10, addBtn, cancelBtn);
        buttons.setAlignment(Pos.CENTER);

        return buttons;
    }

    // Tries to create a movie from the field data
    // - Does data validation and shows an error message if invalid
    // - If successful, sets the 'result' variable
    private void createMovie(ActionEvent e) {
        result = null;

        // Validate title - must be non-empty String
        String title = titleField.getText().trim();
        if (title.length() == 0) {
            errorLabel.setText("Error: Title is blank");
            return;
        }

        // Validate year - must be an integer
        int year;
        try {
            year = Integer.parseInt(yearField.getText());
        } catch (NumberFormatException ex) {
            errorLabel.setText("Error: Year must be an integer");
            return;
        }

        // Validate genre - must match one of the enum values
        Movie.Genre genre;
        try {
            genre = Movie.Genre.valueOf(genreField.getText().toUpperCase());
        } catch (IllegalArgumentException ex) {
            errorLabel.setText("Error: Unrecognized genre");
            return;
        }

        result = Movie.create(title, year, genre);
        this.close();
    }

}