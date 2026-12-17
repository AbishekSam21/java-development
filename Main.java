import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Store store = new Store();

    public static void main(String[] args) {
        Movie[] movies = {
            new Movie("The Shawshank Redemption", "BlueRay", 9.2),
            new Movie("The Godfather", "BlueRay", 9.1),
            new Movie("The Godfather: Part II", "DVD", 9.0),
            new Movie("12 Angry Men", "DVD", 8.9),
            new Movie("The Dark Knight", "BlueRay", 9.0),
            new Movie("Schindler's List", "DVD", 8.9),
            new Movie("The Lord of the Rings: The Return of the King", "BlueRay", 8.9),
            new Movie("Pulp Fiction", "DVD", 8.8),
            new Movie("The Good, the Bad and the Ugly", "DVD", 8.8),
            new Movie("The Lord of the Rings: The Fellowship of the Ring", "DVD", 8.8)
        };

        // Populate the Store using an enhanced for loop.
        for (Movie movie : movies) {
            store.addMovie(movie);
        }

        printStore();
        userInput();
    }

    public static void userInput() {
        try (Scanner scanner = new Scanner(System.in)) {
            String status = "continue";

            while (status.equalsIgnoreCase("continue")) {
                System.out.print("\nPlease choose an integer between 0 - "
                        + (store.getMovieCount() - 1) + ": ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid integer.");
                    scanner.next();
                    continue;
                }

                int choice = scanner.nextInt();

                if (choice < 0 || choice >= store.getMovieCount()) {
                    System.out.println("Invalid movie index. Please choose a number between 0 and "
                            + (store.getMovieCount() - 1) + ".");
                    continue;
                }

                Movie movie = store.getMovie(choice);

                System.out.print("Set a new rating for " + movie.getName() + ": ");

                if (!scanner.hasNextDouble()) {
                    System.out.println("Please enter a valid numeric rating.");
                    scanner.next();
                    continue;
                }

                double rating = scanner.nextDouble();
                movie.setRating(rating);
                store.setMovie(choice, movie);

                printStore();

                System.out.print("To edit another rating, type 'continue': ");
                status = scanner.next();
            }
        }
    }

    public static void printStore() {
        System.out.println("******************************* MOVIE STORE *******************************");
        System.out.println(store);
    }
}

// Movie class
class Movie {

    private String name;
    private String format;
    private double rating;

    public Movie(String name, String format, double rating) {
        this.name = name;
        this.format = format;
        this.rating = rating;
    }

    // Copy constructor
    public Movie(Movie source) {
        this(source.name, source.format, source.rating);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return rating + "\t" + format + "\t\t" + name;
    }
}

// Store class
class Store {

    private final List<Movie> movies;

    public Store() {
        movies = new ArrayList<>();
    }

    public Movie getMovie(int index) {
        return movies.get(index);
    }

    public void setMovie(int index, Movie movie) {
        movies.set(index, movie);
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public int getMovieCount() {
        return movies.size();
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (Movie movie : movies) {
            result.append(movie).append(System.lineSeparator());
        }

        return result.toString();
    }
}
