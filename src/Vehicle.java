public class Vehicle {
    public String brand;
    int speed=100; //top speed

    //Vehicle(String brand,int speed){
      //  this.brand=brand;
        //this.speed=speed;

    //}
    public void start(){
        speed=10;
        System.out.println(brand + "has started. Speed is now "+speed +"km/h");
    }

    public void stop(){
        speed=0;
        System.out.println(brand + "has now stopped. Its speed is now "+speed+"km/h");
    }

    public void display(){
        System.out.println("The vehicle's Brand is "+brand);
        System.out.println("The vehicle's top speed is "+speed);
    }

    @Override
    public String toString(){
        return "Vehicle info[Brand="+brand+", Top Speed= "+speed+"km/h]";
    }
}

