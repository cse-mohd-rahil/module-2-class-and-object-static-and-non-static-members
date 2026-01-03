class Employee {
    int id;
    String name;
    String mailId;
    String contactNumber;
    String aadharNo;
    String panNo;
    String dob;
    int age;
    String gender;
    String maritalStatus;
    String company;
    String branch;
    String department;
    String reportingManager;
    String designation;
    double salary;
    double incentive;
    String uan;
    int yearsOfExperience;
    String city;
    String state;
    static String country;

    void displayEmployeeDetails() {
        System.out.println("----- Employee Details -----");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Mail: " + mailId);
        System.out.println("Contact: " + contactNumber);
        System.out.println("Aadhar: " + aadharNo);
        System.out.println("PAN: " + panNo);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Marital Status: " + maritalStatus);
        System.out.println("Company: " + company);
        System.out.println("Branch: " + branch);
        System.out.println("Department: " + department);
        System.out.println("Reporting Manager: " + reportingManager);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
        System.out.println("Incentive: " + incentive);
        System.out.println("UAN: " + uan);
        System.out.println("Experience: " + yearsOfExperience);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Country: " + country);
        System.out.println("------------------------------");
    }

    void entry() {
        System.out.println(name + " entered the office.");
    }

    void login() {
        System.out.println(name + " logged in.");
    }

    void shortBreak() {
        System.out.println(name + " is on a short break.");
    }

    void task() {
        System.out.println(name + " is working on tasks.");
    }

    void update() {
        System.out.println(name + " updated task status.");
    }

    void meeting() {
        System.out.println(name + " is in a meeting.");
    }

    void reverseExit() {
        System.out.println(name + " returned to the office.");
    }

    void longBreak() {
        System.out.println(name + " is on a long break.");
    }

    void logout() {
        System.out.println(name + " logged out.");
    }

    void exit() {
        System.out.println(name + " exited the office.");
    }
}

