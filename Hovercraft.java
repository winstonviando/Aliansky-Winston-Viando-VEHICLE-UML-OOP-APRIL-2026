class Hovercraft extends Vehicle {

    public Hovercraft(String name, int maxPassengers, int maxSpeed) {
        super(name, maxPassengers, maxSpeed);
    }

    public void enterLand() {
        System.out.println("Hovercraft entering land");
    }

    public void enterSea() {
        System.out.println("Hovercraft entering sea");
    }
}
