package OOPSCONCEPTS;

public class compiletimepolymrhism {

	void mymethod(int a ,int b)
	{
		 System.out.println("the value of a is"+a + "the value of b is" +b); 
			
	}
	void mymethod(int a ,int b,int c)
	{
		 System.out.println("the value of a is"+a + "the value of b is" +b + "the value of c is"+c); 
			
	}
	
	void mymethod(int a ,double c)
	{
		 System.out.println("the value of a is"+a + "the value of c is"+c); 
			
	}
	
	public static void main(String[] args) {
				
		
		compiletimepolymrhism objph=new compiletimepolymrhism();
		objph.mymethod(1, 2);
		objph.mymethod(1, 2, 3);
		objph.mymethod(1, 1.1001);
	}

}
