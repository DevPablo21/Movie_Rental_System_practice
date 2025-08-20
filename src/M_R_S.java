import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

// Base Person class
class Person {
    protected String name;
    protected String email;
    protected String phone;

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    @Override
    public String toString() {
        return "Person[name=" + name + ", email=" + email + ", phone=" + phone + "]";
    }
}

// Staff class inheriting from Person
class Staff extends Person {
    private String staffID;
    private String role;
    private double salary;

    public Staff(String name, String email, String phone,
                 String staffID, String role, double salary) {
        super(name, email, phone);
        this.staffID = staffID;
        this.role = role;
        this.salary = salary;
    }

    public String getStaffID() {
        return staffID;
    }

    public void setStaffID(String staffID) {
        this.staffID = staffID;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Staff ID: " + staffID);
        System.out.println("Role: " + role);
        System.out.println("Salary: $" + salary);
    }

    public void giveRaise(double percentage) {
        this.salary += this.salary * (percentage / 100);
        System.out.println(name + " received a " + percentage + "% raise. New salary: $" + salary);
    }

    @Override
    public String toString() {
        return "Staff[" + super.toString() +
                ", staffID=" + staffID +
                ", role=" + role +
                ", salary=" + salary + "]";
    }
}

// Movie class
class Movie {
    private String title;
    private String genre;
    private int year;
    private boolean available;

    public Movie(String title, String genre, int year) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void rentMovie() {
        if (available) {
            available = false;
        } else {
            System.out.println("Movie is not available for rent.");
        }
    }

    public void returnMovie() {
        available = true;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", year=" + year +
                ", available=" + available +
                '}';
    }
}

// Customer class
class Customer {
    private String customerID;
    private String name;
    private List<Rental> rentalHistory;

    public Customer(String customerID, String name) {
        this.customerID = customerID;
        this.name = name;
        this.rentalHistory = new ArrayList<>();
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Rental> getRentalHistory() {
        return new ArrayList<>(rentalHistory);
    }

    public void addRental(Rental rental) {
        if (!rentalHistory.contains(rental)) {
            rentalHistory.add(rental);
        }
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerID='" + customerID + '\'' +
                ", name='" + name + '\'' +
                ", rentals=" + rentalHistory.size() +
                '}';
    }
}

// Rental class
class Rental {
    private Movie movie;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private static final int DEFAULT_RENTAL_DAYS = 7;

    public Rental(Movie movie, Customer customer) {
        this.movie = movie;
        this.customer = customer;
        this.rentalDate = LocalDate.now();
        this.dueDate = rentalDate.plusDays(DEFAULT_RENTAL_DAYS);
        this.movie.rentMovie();
        this.customer.addRental(this);
        System.out.println(customer.getName() + " has successfully rented " + movie.getTitle());
    }

    public Rental(Movie movie, Customer customer, int rentalDays) {
        this.movie = movie;
        this.customer = customer;
        this.rentalDate = LocalDate.now();
        this.dueDate = rentalDate.plusDays(rentalDays);
        this.movie.rentMovie();
        this.customer.addRental(this);
        System.out.println(customer.getName() + " has successfully rented " + movie.getTitle());
    }

    public Movie getMovie() {
        return movie;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void returnRental() {
        this.returnDate = LocalDate.now();
        movie.returnMovie();
        System.out.println(customer.getName() + " has successfully returned " + movie.getTitle());
    }

    public boolean isOverdue() {
        if (returnDate != null) {
            return false;
        }
        return LocalDate.now().isAfter(dueDate);
    }

    public double calculateLateFee(double dailyLateFee) {
        if (returnDate == null || !isOverdue()) {
            return 0.0;
        }
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return daysLate * dailyLateFee;
    }

    public String getStatus() {
        if (returnDate != null) {
            return "Returned on " + returnDate;
        } else if (isOverdue()) {
            return "OVERDUE since " + dueDate;
        } else {
            return "Due on " + dueDate;
        }
    }

    @Override
    public String toString() {
        return "Rental{" +
                "movie=" + movie.getTitle() +
                ", customer=" + customer.getName() +
                ", rentalDate=" + rentalDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + (returnDate != null ? returnDate : "Not returned") +
                ", status=" + getStatus() +
                '}';
    }
}

// Main class with demonstration
public class M_R_S {
    public static void main(String[] args) {
        // Create staff members
        Staff manager = new Staff(
                "Emily Johnson",
                "emily@movierental.com",
                "555-0101",
                "EMP-1001",
                "Store Manager",
                55000.00
        );

        Staff clerk = new Staff(
                "Michael Chen",
                "michael@movierental.com",
                "555-0102",
                "EMP-1002",
                "Sales Clerk",
                32000.00
        );

        // Create customers
        Customer customer1 = new Customer("C001", "Alice Williams");
        Customer customer2 = new Customer("C002", "Bob Rodriguez");

        // Create movies
        Movie movie1 = new Movie("The Shawshank Redemption", "Drama", 1994);
        Movie movie2 = new Movie("Inception", "Sci-Fi", 2010);
        Movie movie3 = new Movie("The Dark Knight", "Action", 2008);

        // Staff processes rentals
        System.out.println("\n=== Processing Rentals ===");
        Rental rental1 = new Rental(movie1, customer1);
        Rental rental2 = new Rental(movie2, customer1);
        Rental rental3 = new Rental(movie3, customer2);

        // Display rental information
        System.out.println("\n=== Current Rentals ===");
        displayRentalInfo(rental1);
        displayRentalInfo(rental2);
        displayRentalInfo(rental3);

        // Process returns
        System.out.println("\n=== Processing Returns ===");
        System.out.println(customer1.getName() + " is returning " + rental1.getMovie().getTitle());
        rental1.returnRental();

        // Try to rent an already rented movie
        System.out.println("\n=== Attempting to Rent Already Rented Movie ===");
        System.out.println("Is " + movie3.getTitle() + " available? " + movie3.isAvailable());

        // Customer2 returns movie3
        System.out.println("\n" + customer2.getName() + " is returning " + rental3.getMovie().getTitle());
        rental3.returnRental();

        // Now customer1 can rent it
        System.out.println("\n=== Successful Rental After Return ===");
        Rental rental5 = new Rental(movie3, customer1);
        System.out.println("Available? " + movie3.isAvailable());

        // Display customer rental histories
        System.out.println("\n=== Customer Rental Histories ===");
        displayCustomerRentals(customer1);
        displayCustomerRentals(customer2);

        // Staff operations
        System.out.println("\n=== Staff Operations ===");
        clerk.giveRaise(5.0);
        manager.displayInfo();
    }

    private static void displayRentalInfo(Rental rental) {
        System.out.println("\nRental Info:");
        System.out.println("Movie: " + rental.getMovie().getTitle());
        System.out.println("Customer: " + rental.getCustomer().getName());
        System.out.println("Rental Date: " + rental.getRentalDate());
        System.out.println("Due Date: " + rental.getDueDate());
        System.out.println("Status: " + rental.getStatus());
    }

    private static void displayCustomerRentals(Customer customer) {
        System.out.println("\n" + customer.getName() + "'s Rental History:");
        List<Rental> rentals = customer.getRentalHistory();
        if (rentals.isEmpty()) {
            System.out.println("No rentals found");
            return;
        }

        for (Rental rental : rentals) {
            String status = rental.getReturnDate() != null ?
                    "Returned on " + rental.getReturnDate() :
                    "Due on " + rental.getDueDate();
            System.out.println("- " + rental.getMovie().getTitle() +
                    " (" + rental.getRentalDate() + "): " + status);
        }
    }
}