import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Exercise 1
//        System.out.print("Enter first name: ");
//        String firstName = scanner.nextLine();
//        System.out.print("Enter last name: ");
//        String lastName = scanner.nextLine();
//        System.out.print("Enter age: ");
//        int age = scanner.nextInt();
//        scanner.nextLine();
//        System.out.print("Enter nickname: ");
//        String nickname = scanner.nextLine();
//        System.out.println("HELLO " + firstName.toUpperCase() + " " +  lastName.toUpperCase());
//        System.out.println("Age: " + age);
//        System.out.println("Nickname: \"" + nickname + "\"");


        // Exercise 2
//        System.out.print("Enter score 1: ");
//        int scoreOne = scanner.nextInt();
//        scanner.nextLine();
//        System.out.print("Enter score 2: ");
//        int scoreTwo = scanner.nextInt();
//        scanner.nextLine();
//        System.out.print("Enter score 3: ");
//        int scoreThree = scanner.nextInt();
//        int scoreSum = Math.abs(scoreOne + scoreTwo + scoreThree);
//        double scoreAverage = Math.abs(scoreSum / 3);
//
//        scanner.nextLine();
//        System.out.print("Enter a motivational word: ");
//        String motivationalWord = scanner.nextLine();
//        System.out.println("Scores: " + scoreOne +", "+ scoreTwo+", " + scoreThree);
//        System.out.println("Sum = " + scoreSum);
//        System.out.println("Average = "+ scoreAverage);
//        if (scoreOne > scoreTwo && scoreOne > scoreThree){
//            System.out.println("Highest = "+ scoreOne);
//        } else if (scoreTwo > scoreOne && scoreTwo > scoreThree) {
//            System.out.println("Highest = "+ scoreTwo);
//        } else if (scoreThree > scoreOne && scoreThree> scoreTwo) {
//            System.out.println("Highest = "+ scoreThree);
//        }else {
//            System.out.println("Highest = I have no idea whats the highest");
//        }
//        System.out.println("Word in UPPERCASE: "+ motivationalWord.toUpperCase());
//        System.out.println("Word in lowercase: "+ motivationalWord.toLowerCase());
//        System.out.println("Word length: "+ motivationalWord.length());


        // Example 3
//        System.out.print("Enter phrase 1: ");
//        String phraseOne = scanner.nextLine();
//        System.out.print("Enter phrase 2: ");
//        String phraseTwo = scanner.nextLine();
//        System.out.print("Enter phrase 3: ");
//        String phraseThree = scanner.nextLine();
//        System.out.print("Enter your favorite letter: ");
//        String favLetter = scanner.nextLine();
//        System.out.println(phraseOne.toLowerCase());
//        System.out.println(phraseTwo.toLowerCase());
//        System.out.println(phraseThree.toLowerCase());
//        System.out.println("Your favorite letter is \"" + favLetter + "\"");


        // Example 4
//        System.out.print("Enter snack 1: ");
//        String snackOne = scanner.nextLine();
//        System.out.print("Enter rating for " + snackOne + ": ");
//        int ratingOne = scanner.nextInt();
//        scanner.nextLine();
//
//        System.out.print("Enter snack 2: ");
//        String snackTwo = scanner.nextLine();
//        System.out.print("Enter rating for " + snackTwo + ": ");
//        int ratingTwo = scanner.nextInt();
//        scanner.nextLine();
//
//        System.out.print("Enter snack 3: ");
//        String snackThree = scanner.nextLine();
//        System.out.print("Enter rating for " + snackThree + ": ");
//        int ratingThree = scanner.nextInt();
//        scanner.nextLine();
//
//        System.out.println(snackOne.toUpperCase() + " - " + ratingOne + "/10");
//        System.out.println(snackTwo.toUpperCase() + " - " + ratingTwo + "/10");
//        System.out.println(snackThree.toUpperCase() + " - " + ratingThree + "/10");
//        double ratingAverage = Math.abs((ratingOne + ratingTwo + ratingThree) / 3);
//        System.out.println("Average rating: " + ratingAverage);


        // Example 5
        System.out.print("Enter number 1: ");
        int numberOne = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter number 2: ");
        int numberTwo = scanner.nextInt();
        scanner.nextLine();

        double sumOfNums = Math.abs(numberOne + numberTwo);
        double diffOfNums = Math.abs(numberOne - numberTwo);
        double productOfNums = Math.abs(numberOne * numberTwo);

        System.out.print("Enter a status message: ");
        String statusMessage = scanner.nextLine();
        System.out.println("Sum = " + sumOfNums);
        System.out.println("Difference = " + diffOfNums);
        System.out.println("Product = " + productOfNums);
        System.out.println("Message in UPPERCASE: " + statusMessage.toUpperCase());
        System.out.println("Message in lowercase: " + statusMessage.toLowerCase());
        System.out.println("Message length: " + statusMessage.length());
        System.out.println("Saved to \"C:\\Users\\Public\\Titles\" ");

    }
}