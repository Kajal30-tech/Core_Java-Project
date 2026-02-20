package booking;

import java.util.List;
import movies.Movie;

public class Booking {

    public static void showMovies(List<Movie> movieList) {
        System.out.println("\nAvailable Movies:");
        for (int i = 0; i < movieList.size(); i++) {
            System.out.println((i + 1) + ". " + movieList.get(i));
        }
    }

    public static void bookTicket(List<Movie> movieList, int index, int seats) {
        Movie movie = movieList.get(index);
        if (movie.bookSeats(seats))
            System.out.println("Booking Successful!!");
        else
            System.out.println("Seats not available!");
    }
}