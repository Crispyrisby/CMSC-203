import java.util.*;

public class MovieDriver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String continueInput;

        do {
            // Create a new Movie object
            Movie movie = new Movie();

            // Prompt the user for the movie title
            System.out.println("Enter the title of a movie:");
            String title = input.nextLine();
            movie.setTitle(title);

            // Prompt the user for the movie rating
            System.out.println("Enter the movie’s rating:");
            String rating = input.nextLine();
            movie.setRating(rating);

            // Prompt the user for the number of tickets sold
            System.out.println("Enter the number of tickets sold at a (unnamed) theater:");
            int ticketsSold = input.nextInt();
            movie.setSoldTickets(ticketsSold);

            input.nextLine(); // consume newline

            // Display the movie information
            System.out.println(movie.toString());

            // Ask if user wants to continue
            System.out.println("Do you want to enter another? (yes or no)");
            continueInput = input.nextLine();

        } while (continueInput.equalsIgnoreCase("yes") || continueInput.equalsIgnoreCase("y"));
        
        if (!continueInput.equalsIgnoreCase("y")) 
        {
            System.out.println("Goodbye");
        }
        
    }
}
