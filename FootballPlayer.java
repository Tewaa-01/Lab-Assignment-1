import java.util.Scanner;

public class FootballPlayer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter player name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter height in meters (e.g., 1.75): ");
        double heightMeters = sc.nextDouble();

        System.out.print("Enter weight in pounds (e.g., 135): ");
        double weightPounds = sc.nextDouble();

        System.out.print("Enter jersey number (int): ");
        int jersey = sc.nextInt();

        System.out.println("Player Name - " + name);
        System.out.println("Age - " + age);
        System.out.println("Height - " + heightMeters + "m");
        System.out.println("Weight - " + (int)weightPounds + "lbs");
        System.out.println("Jersey Number - " + jersey);


        final double POUND_TO_KG = 0.45359237;
        final double METER_TO_CM = 100.0;

        double weightKgExact = weightPounds * POUND_TO_KG;  
        int weightKg = (int) (weightKgExact);               
        int heightCm = (int) (heightMeters * METER_TO_CM);  

        System.out.println("Player Name - " + name);
        System.out.println("Age - " + age);
        System.out.println("Height in centimeters - " + heightCm + "cm");
        System.out.println("Weight in kilograms - " + weightKg + "kg");
        System.out.println("Jersey Number - " + jersey); 

        System.out.println("Current age: " + age);
        age++;               
        jersey--;           
        System.out.println("New age after one season: " + age);
        System.out.println("New jersey number after penalty: " + jersey);

         boolean eligible = (age >= 18) && (age <= 35) && (weightKg < 90);

        System.out.println(eligible? "Eligible" : "Not Eligible");

        boolean problem = (age < 18) || (weightKg >= 90);
        if (problem) {
            System.out.println("Player has a problem (either too young or too heavy)");
        }

        boolean notEligible = !eligible;
        if (notEligible) {
            System.out.println("Not Eligible (via NOT of the original condition)");
        }

        String category;
        if (age < 20) {
            category = "Rising Star";
        } else if (age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }

        String playerCategory;
        if (age < 20) {
            playerCategory = "Rising Star";
        } else if (age >= 20 && age <= 30) {
            playerCategory = "Prime Player";
        } else {
            playerCategory = "Veteran";
        }
        System.out.println("Player Category: " + playerCategory);

        String playerPosition;
        switch (jersey) {
            case 1:
                playerPosition = "Goalkeeper";
                break;
            case 2:
            case 5:
                playerPosition = "Defender";
                break;
            case 6:
            case 8:
                playerPosition = "Midfielder";
                break;
            case 7:
            case 11:
                playerPosition = "Winger";
                break;
            case 9:
                playerPosition = "Striker";
                break;
            case 10:
                playerPosition = "Playmaker";
                break;
            default:
                playerPosition = "Position not known";
                break;
        }
        System.out.println("Player Position: " + playerPosition);

        switch (jersey) {
            case 2:
                System.out.println("You entered jersey number 2");
            case 6:
                System.out.println("You entered jersey number 6");
            case 7:
                System.out.println("You entered jersey number 7");
                break;
            default:
                System.out.println("Jersey number not 2, 6, or 7");
                break;
        }

    
        switch (jersey) {
            case 2, 5 -> System.out.println("Position: Defender");
            case 6, 8 -> System.out.println("Position: Midfielder");
            case 7, 11 -> System.out.println("Position: Winger");
            case 9 -> System.out.println("Position: Striker");
            case 10 -> System.out.println("Position: Playmaker");
            default -> System.out.println("Position not known");
        }


        String lineupDecision;
        if (playerCategory.equals("Prime Player")) {
            if (weightKg < 80) {
                lineupDecision = "Starting Lineup";
            } else {
                lineupDecision = "Bench";
            }
        } else {
            lineupDecision = "Bench";
        }
        System.out.println("Lineup Decision: " + lineupDecision);

                String finalDecision = eligible ? "Play" : "Rest";
                System.out.println("Final Decision: " + finalDecision);
                
            }
        }



