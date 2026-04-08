class SeaVessel extends Vehicle {

    protected int displacement;

    public SeaVessel(String name, int maxPassengers, int maxSpeed, int displacement) {
        super(name, maxPassengers, maxSpeed);
        this.displacement = displacement;
    }

    public void launch() {
        System.out.println(name + " is launching to sea");
    }
}
