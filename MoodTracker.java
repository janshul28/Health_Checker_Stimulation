package Mental_Health_Simulation;

import java.util.Scanner;

public class MoodTracker {

    public String askMood(Scanner sc, User user) {
        System.out.println("Hii" + user.getName() +", how are you feeling today?");
        System.out.println("\"Option: Happy, Sad, Anxious, Angry, Tired, Excited, Okay\"");
        System.out.println("Your mood :");
        String mood = sc.nextLine();
        return mood;
    }
}