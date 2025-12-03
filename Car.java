class Car extends Vehicle {

    @Override
    void accelerate() {
        System.out.println("Car accelerating");
    }

    @Override
    void brake() {
        System.out.println("Car braking");
    }
}
