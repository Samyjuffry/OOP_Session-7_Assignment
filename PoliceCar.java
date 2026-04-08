public class PoliceCar extends Vehicle implements IsEmergency, IsLandVehicle {
    int badgeNumber; 

    public PoliceCar(String name, int maxPassengers, int maxSpeed, int badgeNumber) {
        super(name, maxPassengers, maxSpeed);
        this.badgeNumber = badgeNumber;
    }

    @Override
    public void soundSiren() {
        System.out.println("Siren sounding: Bee-Doo Bee-Doo!");
    }

    @Override
    public void drive() {
        System.out.println("Police car is patrolling the streets.");
    }

    public void arrestSuspect() {
        System.out.println("Suspect has been apprehended by officer #" + badgeNumber);
    }
}