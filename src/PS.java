import org.testng.annotations.BeforeTest;

public class PS {
	
	// this will run first 
	// Note: ALL the methods in this class will be store when the inherit this class
	@BeforeTest
	public void beforemethod() {
			System.out.println("I'll run before :) ");
	}

	public void parent() {
		System.out.println("I'm parent class!");
	}

}


