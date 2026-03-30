public class Demo {

    static void main(String[] args) {
        Vehicle v1= new Vehicle();
        v1.brand="Toyota";
        v1.display();

        Car c1= new Car();
        c1.brand="Honda";
        c1.numberOfDoors=4;
        c1.fuelType="High Octane";
        c1.display();

        ElectricCar e1=new ElectricCar();
            e1.brand="Tesla";
            e1.numberOfDoors=2;
            e1.chargingTime=8;
            e1.batteryCapacity=20;
            e1.display();

    }
}
