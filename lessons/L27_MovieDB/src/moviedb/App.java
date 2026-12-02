package moviedb;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application {

    // The Table View containing the list of movies
    private TableView<Movie> movieTable;

    @Override
    public void start(Stage stage) throws Exception {
        // Set the root layout = Border Layout
        BorderPane pane = new BorderPane();
        pane.setStyle("-fx-font-size: 18px"); // set global font size

        // 1. Create the Movie Table
        movieTable = createMovieTable();
        pane.setCenter(movieTable);    // put table in center of layout

        // 2. Load the Movie Data from a csv file and add it to the table
        File file = new File("data/movies.csv");
        ObservableList<Movie> movieData = loadMovieData(file);
        movieTable.setItems(movieData);

        // 3. Create the header and add it to the top bar
        HBox header = createHeader();
        pane.setTop(header);

        // Make Scene with root layout, width, height
        Scene scene = new Scene(pane, 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    // Method that gets called when the 'Add' button is clicked
    // - Shows the MovieForm window, then adds the result to the table data
    private void onAddClick(ActionEvent e) {
        MovieForm movieForm = new MovieForm(movieTable.getScene().getWindow());
        movieForm.showAndWait();
        Movie newMovie = movieForm.getResult();
        if (newMovie != null) {
            movieTable.getItems().add(newMovie);
        }
    }

    // Method that gets called when the 'Delete' button is clicked
    // - Gets the currently selected movie and removes it from the table
    private void onDelClick(ActionEvent e) {
        Movie selectedMovie = movieTable.getSelectionModel().getSelectedItem();
        if (selectedMovie != null) {
            movieTable.getItems().remove(selectedMovie);
        }
    }

    // Creates and returns an empty TableView of Movies
    // - Contains 3 columns: Title, Year, Genre
    private TableView<Movie> createMovieTable() {
        TableView<Movie> table = new TableView<Movie>();

        TableColumn<Movie, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(cell -> cell.getValue().title());

        TableColumn<Movie, Number> yearCol = new TableColumn<>("Year");
        yearCol.setCellValueFactory(cell -> cell.getValue().year());

        TableColumn<Movie, Movie.Genre> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(cell -> cell.getValue().genre());

        table.getColumns().addAll(titleCol, yearCol, genreCol);

        return table;
    }

    // Creates a header layout with 2 buttons: Add and Delete
    private HBox createHeader() {
        Button addBtn = new Button("Add");
        addBtn.setPrefWidth(150);
        addBtn.setOnAction(this::onAddClick);

        Button delBtn = new Button("Delete");
        delBtn.setPrefWidth(150);
        delBtn.setOnAction(this::onDelClick);

        HBox header = new HBox(addBtn, delBtn);
        header.setStyle("-fx-font-size: 24px");
        return header;
    }

    // Reads the given csv file and creates a list of Movies
    // CSV file is format: "TITLE,YEAR,GENRE"
    private ObservableList<Movie> loadMovieData(File file) {
        ArrayList<Movie> movies = new ArrayList<Movie>();
        try (Scanner scanner = new Scanner(file)) {

            scanner.nextLine(); // Ignore first line (header)

            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length < 3) continue;

                // parts = [ title, year, genre ]
                String title = parts[0];
                Integer year = Integer.parseInt(parts[1]);
                Movie.Genre genre = Movie.Genre.valueOf(parts[2].toUpperCase());

                movies.add(Movie.create(title, year, genre));
            }
        } catch (IOException e) {
            System.err.println("Could not open file " + file);
            System.err.println(e);
        }

        // Convert ArrayList -> ObservableList 
        return FXCollections.observableArrayList(movies);
    }
    
    public static void main(String[] args) {
        launch(args);
    }

}
