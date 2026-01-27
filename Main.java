import java.util.Scanner;

public class Main {
public static void main(String[] args){
Scanner input = new Scanner(System.in); 
boolean bookTrip = true;


while (booktrip){
BeachTrip currentTrip = bookTrip(input);
System.out.println(currentTrip);
System.out.println("Do you  want to book another trip?(y/n)");
String response = input.nextLine();
if ( response.equals("n") ) {
    bookTrip = false;
} else {
    bookTrip = true;
}

}

}


public static BeachTrip bookTrip(Scanner scan) {
    // 1. create a blank travel object 


BeachTrip newTrip = new BeachTrip();

System.out.println("What is your name?");
String clientName = scan.nextLine();

System.out.println("Where do you want to go?");
String clientDesination = scan.nextLine(); 

System.out.println("How many days?");
int clientDuration = scan.nextInt();

System.out.println("Are you outdoorsy? Type True or false");
boolean clientOutdoorsy = scan.nextBoolean();

// 3. call mutator methods(setters) to update object 
newtrip.setTravelerName(clientName); 
newTrip.setDestination(clientDesination);
newTrip.setDurationInDays(clientDuration);
newTrip.setIsOutdoorsy(clientOutdoorsy);
newTrip.setTotalCost(clientDuration);


//4. return completed travel object
return newTrip;
    }
}