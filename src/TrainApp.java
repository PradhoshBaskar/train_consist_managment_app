import java.util.ArrayList;
import java.util.List;

public class TrainApp {
    public static void main(String[] args) {
        // Sample implementation for train consist management
        List<String> trainComponents = new ArrayList<>();
        trainComponents.add("Locomotive");
        trainComponents.add("Boxcar");
        trainComponents.add("Flatcar");
        
        System.out.println("Train Components:");
        for (int i = 0; i < trainComponents.size(); i++) {
            System.out.println((i + 1) + ". " + trainComponents.get(i));
        }
    }
}