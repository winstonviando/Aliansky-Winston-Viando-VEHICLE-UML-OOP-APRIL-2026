/* POLICE CAR */

class PoliceCar extends Vehicle implements IsLandVehicle, IsEmergency {

    private int numWheels;
    public int getNumWheels() {
        return numWheels;
    }

    private boolean hasRadio;

    public boolean isHasRadio() {
        return hasRadio;
    }

    public void setHasRadio(boolean hasRadio) {
        this.hasRadio = hasRadio;
    }

    public PoliceCar(String name, int maxPassengers, int maxSpeed, int numWheels, boolean hasRadio) {
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
        this.hasRadio = hasRadio;
    }

    public void drive() {
        System.out.println("Police car driving fast");
    }

    public void soundSiren() {
        System.out.println("WEE WOO WEE WOO!");
    }

    public void callBackup() {
        System.out.println("Police calling backup");
    }
}
