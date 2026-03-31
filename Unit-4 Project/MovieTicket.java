import java.util.*;

public class MovieTicket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Show show1 = new Show("Avengers", 10);
        show1.display();

        try {
            System.out.print("Enter customer name: ");
            String name = sc.nextLine();
            Customer c = new Customer(name);

            System.out.print("Enter number of seats to book: ");
            int seats = sc.nextInt();

            show1.bookSeat(seats);
            System.out.println("Booking successful for " + c.name);

        } catch (SeatNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input!");

        } finally {
            System.out.println("Thank you for using booking system!");
        }

        show1.display();
    }
}

class SeatNotAvailableException extends Exception {
    public SeatNotAvailableException(String message) {
        super(message);
    }
}

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Show {
    String movieName;
    int availableSeats;

    Show(String movieName, int seats) {
        this.movieName = movieName;
        this.availableSeats = seats;
    }

    void bookSeat(int seats) throws SeatNotAvailableException {
        if (seats > availableSeats) {
            throw new SeatNotAvailableException("Seats not available!");
        }
        availableSeats -= seats;
    }

    void display() {
        System.out.println(movieName + " | Available Seats: " + availableSeats);
    }
}