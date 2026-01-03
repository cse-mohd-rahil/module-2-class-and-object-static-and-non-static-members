class Student{
	int id;
	String name;
	String mailId;
	long contactNumber;
	static String city;
	static String state;
	static String country;
	public void displayStudentDetails(){
		System.out.println("Student Details\n-----------------------");
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Mail Id: "+mailId);
		System.out.println("Contact number: "+contactNumber);
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
		System.out.println();
	}
}