class StudentConstructor{
	int id;
	String name;
	long contactNumber;

	StudentConstructor(int id, String name, long contactNumber){           //constructor
		this.id = id;
		this.name = name;
		this.contactNumber = contactNumber;               
	}

	static String college;
	static String city;
	static String state;
	static String country;
	
	static{
		city = "Bangalore";
		state = "Karnataka";
		country = "India";
		college = "Lovely Professional University";
	}
	
	public void displayStudentDetails(){
		System.out.println("Student Id: "+id);
		System.out.println("Student name: "+name);
		System.out.println("Student's Contact Number: "+contactNumber);
		System.out.println("College name: "+college);
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
		System.out.println();
	}
}
