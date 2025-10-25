package OOPSCONCEPTS;

abstract class animal
{
	
	abstract void sound();
	void sleep() {
		System.out.println("All animals are sleeping");
		
				
	}
}
	 class cat extends animal
	{
		void sound()
		{
			System.out.println("All animal will make sound");
		}
		
	}
			
	

public class AbstractClass {

	public static void main(String[] args) {
		
    cat obj=new cat();
	obj.sound();
	obj.sleep();
		
	}
}

