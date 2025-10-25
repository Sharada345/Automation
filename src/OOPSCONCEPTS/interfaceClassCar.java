package OOPSCONCEPTS;
interface vehicle
{
	
	void start();//Abstract method
	void stop();//Abstract method
	default void fueltype() {
		System.out.println("petrol or Diesel");
		
		}
	static void Maintenance() {
		
		System.out.println("all vehicles serviced regularly");
	}

	}
class car implements vehicle
{
	public void start()
	{
		
		System.out.println("press the button to start");
	}
	
	public void stop()
	{
		System.out.println("press the button to stop");
	}
	
	
	}

public class interfaceClassCar {

	public static void main(String[] args) {
		
	//	car c=new car();
	//	c.start();
		
		//c.stop();
	//	c.fueltype();
	//vehicle.Maintenance();
	
		vehicle vh=new car();
		vh.start();
		vh.stop();
		vh.fueltype();
		vehicle.Maintenance();
		}

}
