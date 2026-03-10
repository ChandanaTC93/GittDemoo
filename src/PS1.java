import org.testng.annotations.Test;

public class PS1 extends PS{  //extends is a keyword to inherit the 'PS class' all the methods and tests and run in PS1 class

	@Test
	public void inhrt() {
		parent();
		PS2 ps2 = new PS2(3);  //creating object to inherit the PS2 file, and create parameterized constructor 
		// PS2(1) passing the value which asks to create constructor in PS2 file
		int a=1;  //variable declaration on the values
		System.out.println(ps2.incrmt());
		System.out.println(ps2.decrmt());
		////using the ps2 below without creating one more object instead we inherited the class in PS2 
		System.out.println(ps2.multiplyTwo()); //using the ps2 
		System.out.println(ps2.multiplyThree()); //using the ps2 
	}
	
}
