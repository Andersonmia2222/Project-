import java.util.Scanner;

public class Main {
public static void main(String[] args){
Scanner input = new Scanner(System.in); 
boolean bookTrip = ;

while (booktrip){
beachTrip trip = bookTrip(input);
System.out.println(trip);
System.out.print("Would you like to log another trip?(Y/N): ");
String response = input.next();
 if (response.equalsIgnoreCase("Y")) {
  bookTrip = true;
 } else {
bookTrip = false;
}
}
} 

public static BeachTrip bookTrip(Scanner input) {

BeachTrip trip = new BeachTrip();

System.out.print("Enter traveler name: ");
trip.setTravelerName(input.next());

System.out.print("Enter destination: ");
trip.setDestination(input.next());

System.out.print("Enter duration in days: ");
int days = input.nextInt();
trip.setDurationInDays(days);
trip.setTotalCost(days);

System.out.print("Is this an outdoorsy trip? (true/false): ");
 trip.setIsOutdoorsy(input.nextBoolean());

System.out.print("Enter hotel rating: ");
trip.setHotelRating(input.nextDouble());

return trip;
    }
}
