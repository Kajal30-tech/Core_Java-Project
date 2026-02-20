package booking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import movies.Movie;

public class MainApp {

    public static void main(String[] args) {

        // Step 1: Create movie list
        List<Movie> movieList = new ArrayList<>();
        movieList.add(new Movie("Avengers", 10));
        movieList.add(new Movie("Jawan", 8));
        movieList.add(new Movie("Pushpa", 12));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== MOVIE BOOKING SYSTEM ======");
            System.out.println("1. Show Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Booking.showMovies(movieList);
                    break;

                case 2:
                    Booking.showMovies(movieList);
                    System.out.print("Select movie number: ");
                    int index = sc.nextInt() - 1;

                    System.out.print("Enter number of seats: ");
                    int seats = sc.nextInt();

                    Booking.bookTicket(movieList, index, seats);
                    break;

                case 3:
                    System.out.println("Thank you! Visit again.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
