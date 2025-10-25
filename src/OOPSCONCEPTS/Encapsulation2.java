
package OOPSCONCEPTS;


public class Encapsulation2 {

	
	public static void main(String[] args) {
		Encapsulation1 encap=new Encapsulation1();
		
		//System.out.println(encap.age=18);
		//System.out.println(encap.name="Sharada");
		
		encap.setAge(5);
		encap.setName("Sharada");
		
		System.out.println(encap.getAge());
		System.out.println(encap.getName());
		

	}

}
