import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Construct a PoliceCar object
        PoliceCar myPoliceCar = new PoliceCar("Interceptor", 2, 160, 9924);

        // Add it to the list
        List<Vehicle> myList = new ArrayList<>();
        myList.add(myPoliceCar);

        // Run methods to verify
        System.out.println("Vehicle in list: " + myList.get(0).name);
        myPoliceCar.drive();
        myPoliceCar.soundSiren();
        myPoliceCar.arrestSuspect();
    }
}