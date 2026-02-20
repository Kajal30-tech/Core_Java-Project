package movies;

public class Movie {

    private String name;
    private int availableSeats;

    public Movie(String name, int availableSeats) {
        this.name = name;
        this.availableSeats = availableSeats;
    }

    public boolean bookSeats(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }

    public String toString() {
        return name + " (Seats: " + availableSeats + ")";
    }
}
