package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            try{
                String[] quotes = new String[10];

                // Add quotes to the array
                quotes[0] = "The best way to get started is to quit talking and begin doing. – Walt Disney";
                quotes[1] = "Don't watch the clock; do what it does. Keep going. – Sam Levenson";
                quotes[2] = "Success is not the key to happiness. Happiness is the key to success. – Albert Schweitzer";
                quotes[3] = "It always seems impossible until it’s done. – Nelson Mandela";
                quotes[4] = "The future depends on what you do today. – Mahatma Gandhi";
                quotes[5] = "Believe you can and you're halfway there. – Theodore Roosevelt";
                quotes[6] = "Do what you can, with what you have, where you are. – Theodore Roosevelt";
                quotes[7] = "Hard work beats talent when talent doesn’t work hard. – Tim Notke";
                quotes[8] = "Don’t be pushed around by the fears in your mind. Be led by the dreams in your heart. – Roy T. Bennett";
                quotes[9] = "Your time is limited, so don’t waste it living someone else’s life. – Steve Jobs";


                //prompt user to select a number between 1-10 and display that quote
                System.out.println("Select a number between 1-10 and display that quote: ");
                int number = scanner.nextInt();
                scanner.nextLine();
                number--;

                System.out.println(quotes[number]);

            } catch (Exception e){
                System.out.println("Invalid selection");
            }
            System.out.println("Would you like to see another? Y/N");
        } while(scanner.nextLine().equalsIgnoreCase("Y"));

    }
}

//        for (int i = 0; i<quotes.length; i++){
//            if(number == (i + 1)){
//                System.out.println(quotes[i]);
//            }
//        }