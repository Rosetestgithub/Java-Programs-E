package Programs;

class Employee{
	String empID, empName;
	double empSalary;
	int empAge;
	
	public Employee() {
		this.empID="E001";
		this.empName="Rose";
		this.empSalary=20000;
		this.empAge=30;
	}
	
	public Employee(String empID, String empName) {
		this.empID=empID;
		this.empName=empName;
		this.empSalary=30000;
		this.empAge=35;
	}
	
	public Employee(String empID,String empName,double empSalary,int empAge) {
		this.empID=empID;
		this.empName=empName;
		this.empSalary=empSalary;
		this.empAge=empAge;
	}
	
	public void getDetails() {
		System.out.println("Employee ID:"+empID+"\n"+"Employee Name:"+empName+"\n"+"Employee Salary:"+empSalary+"\n"+"Employee Age:"+empAge);
	}
	
}

class Manager extends Employee{
	String designation, department;
	public Manager() {
		super("E004","Amal");
		this.designation="Manager";
		this.department="Sales";
	}
	
	public void getDetails() {
		super.getDetails();
		System.out.println("Employee Designation:"+designation+"\nDepartment:"+department);
	}
}
	
public class EmployeeDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee employee=new Employee();
		System.out.println("Details of the Employee");
		employee.getDetails();
		
		System.out.println("\nDetails of the Employee1");
		Employee employee1=new Employee("E002","Anu");
		employee1.getDetails();
		
		System.out.println("\nDetails of the Employee2");
		Employee employee2=new Employee("E003","Sreya",40000,30);
		employee2.getDetails();
		
		System.out.println("\nDetails of the Manager");
		Employee employee3=new Manager();
		employee3.getDetails();

	}

}
