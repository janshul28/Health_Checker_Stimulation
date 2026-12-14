package Mental_Health_Simulation;

import java.util.Random;

public class QuoteProvider {

    private static String quotes[] = {
        "The greatest glory in living lies not in never falling, but in rising every time we fall. - Nelson Mandela",
        "The only impossible journey is the one you never begin. - Tony Robbins",
        "In the middle of every difficulty lies opportunity. - Albert Einstein",
        "What lies behind us and what lies before us are tiny matters compared to what lies within us. - Ralph Waldo Emerson",
        "You are braver than you believe, stronger than you seem, and smarter than you think. - A.A. Milne"
    };

    public String getRandomQuote() {
        Random rand = new Random();
        return quotes[rand.nextInt(quotes.length)];
    }


}