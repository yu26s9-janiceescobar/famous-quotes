package com.pluralsight;
import com.pluralsight.ui.Console;
public class Main {
    /**
     * Displays a quote based on the number user enters, repeats until user decides to quit program.
     * @param quotes the list of quotes.
     */
    private static void randomNumInput(String[] quotes){
        int index;
        String repeat;

        do {
            try {
                index = Console.promptForInt("Enter a number between 1-10: ");
                System.out.println(quotes[index - 1]);
                do{
                    repeat = Console.promptForString("Please select (y) to see another quote or (n) to exit: ");
                    if (!repeat.equalsIgnoreCase("y") && !repeat.equalsIgnoreCase("n")){
                        Console.errorMessage();
                    }
                }
                while(!repeat.equalsIgnoreCase("y") && !repeat.equalsIgnoreCase("n"));

            }catch (Exception e) {
                Console.errorMessage();
                repeat = "n";
                index = 11;
            }
        }
        while ((index > 10) || (repeat.equalsIgnoreCase("y")));
    }

    /**
     * Creates a list of quotes.
     */
    public static void main(String[] args){
        String[] quotes = new String[10];
        quotes[0] = "You do not rise to the level of your goals. You fall to the levels of your systems.";
        quotes[1] = "The quality of your habits determines the quality of your life.";
        quotes[2] = "Life is only as good as your mindset. A negative mind will never give you a positive life.";
        quotes[3] = "What we think, we become.";
        quotes[4] = "Everything I lose, creates space for what I need.";
        quotes[5] = "Until we can manage time, we can manage nothing else.";
        quotes[6] = "Time is not refundable, use it with intention.";
        quotes[7] = "Success is the product of daily habits.";
        quotes[8] = "Every action you take is a vote for the type of person you wish to become.";
        quotes[9] = "Habits do not restrict freedom, they create it.";
        randomNumInput(quotes);

    }
}
