public class ElectricCar extends Car{
    public int batteryCapacity;
    int chargingTime;


    @Override
    public void display(){
        System.out.println("An electric car of brand "+brand+" having "+numberOfDoors+" number of doors, has a battery capacity of "+batteryCapacity+ "kWh"+chargingTime+"hours to fill its battery");
    }

    @Override
    public String toString(){
        return "An Electric car of battery capacity "+batteryCapacity+"kWh takes "+chargingTime+" hours to fill its battery";

    }
}
