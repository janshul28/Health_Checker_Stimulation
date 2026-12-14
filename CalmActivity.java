package Mental_Health_Simulation;

public class CalmActivity {

    public void breathingExercise(){
        System.out.println("We will start with a simple breathing exercise.");
        try {
            for(int i=0; i<3; i++){
                System.out.println("Breath in...");
                Thread.sleep(3000);
                System.out.println("Hold...");
                Thread.sleep(2000);
                System.out.println("Breath out...");
                Thread.sleep(3000);
            }
        }catch (InterruptedException e) {
            // To do Auto-generated catch block
            e.printStackTrace();
            System.out.println("Exercise interrupted. Please try again later.");
        }
        System.out.println("Great job! I hope you feel more relaxed now.");
    }
}