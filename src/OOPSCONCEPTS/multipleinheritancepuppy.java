package OOPSCONCEPTS;

public class multipleinheritancepuppy implements AnimalInterface,doginterface {
	
	public void eat()
	{
		System.out.println("I am from animal interface");	}
	
	public void sleep()
	{
		System.out.println("I am from dog interface");	}
		

	public static void main(String[] args) {
		
		multipleinheritancepuppy obj=new multipleinheritancepuppy();
		obj.eat();
		obj.sleep();
	}

}
