package moviedb;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

public record Movie(SimpleStringProperty title, SimpleIntegerProperty year, 
                    SimpleObjectProperty<Genre> genre) {
    public enum Genre {
        COMEDY, ACTION, DRAMA, SCI_FI, HORROR
    }

    public static Movie create(String title, int year, Genre genre) {
        return new Movie(new SimpleStringProperty(title), 
                        new SimpleIntegerProperty(year),
                        new SimpleObjectProperty<Genre>(genre));
    }
}
