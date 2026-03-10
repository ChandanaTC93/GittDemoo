public class PS2 extends PS3 { //inheriting the PS3 methods to access it here
	
	int a; //this is a Global variable belongs to all the methods in this class 
	
	public PS2(int a) {//this is a constructor for the class PS2, Note: the constructor name always should be the respective class name
		//above int a hold value 1
		//this.a is representing the Global variable
		super(a);  //super() constructor keyword should be mention before and uses the variable of PS3 constructor 
		this.a = a;  // PS2(int a) this is only for the constructor.
	}

	public int incrmt(){
		a = a+9;
		return a;
	}
	
	public int decrmt(){
		a= a-6;
		return a;
	}
	

}
