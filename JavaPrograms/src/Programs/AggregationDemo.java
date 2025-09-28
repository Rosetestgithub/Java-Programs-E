package Programs;

class Address{
	String city,state,country;
	
	public Address(String city,String state,String country) {
		this.city=city;
		this.state=state;
		this.country=country;
	}	
}

class Student{
	int id;
	String name;
	Address address;//Student HAS-A address(there is has a relatioship between student and address)
	
	public Student(int id,String name,Address address) {
		this.id=id;
		this.name=name;
		this.address=address;	
		}
	
	public void display() {
		System.out.println("Student id:"+id+" \t Student name:"+name);
		System.out.println("Student Address:"+address.city+"\t"+address.state+"\t"+address.country);
		
	}
}

public class AggregationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Address address=new Address("Kochi","Kerala","India");
		Student student=new Student(100,"Rose",address);
		System.out.println("Details of the student:");
		student.display();
	}

}
