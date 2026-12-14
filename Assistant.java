package Mental_Health_Simulation;

import java.util.Scanner;

public class Assistant {

    private User user;
    private CalmActivity ca;
    private QuoteProvider qp;
    private MoodTracker mt;

    Assistant(User user) {
        this.user = user;
        ca = new CalmActivity();
        qp = new QuoteProvider();
        mt = new MoodTracker();
    }

    public void startSession (Scanner sc){
        String mood = mt.askMood(sc, user);
        user.addMoodHistory(mood);
        System.out.println("Logging the mood history");
        user.addMoodHistory(mood);

        qp.getRandomQuote();
        System.out.println("Would you like to do some Exercise? (yes/no):");
        String ans = sc.nextLine().trim().toLowerCase();
        
        if (ans.equals("yes")) {
            ca.breathingExercise();
        } else {
            System.out.println("Thank you for initiating this session!");
        }

    }

    public void showMoodHistory(){
        for(String mood : user.getMoodHistory()) {
            System.out.println(mood+",");
        }
        System.out.println();
    }
    
}