public class Car extends Vehicle {
    int numberOfDoors;
    String fuelType;

    //Car(String brand,int speed, int numberOfDoor, String fuelType){
      //  super(brand,speed);
        //this.numberOfDoors=numberOfDoor;
          //      this.fuelType=fuelType;
   // }
    @Override
    public void display(){
        System.out.println("The car of brand "+brand+" has "+numberOfDoors+" number of doors and uses "+fuelType+" fuel");

    }

    @Override
    public String toString() {
        return "The car of brand "+brand+" has "+numberOfDoors+" and uses "+fuelType+" fuel";
    }
}
