class details{
	String name;
	int rollNo;
	double marks;

	double updateMarks(double cMark){
		this.marks=this.marks+cMark;
		return this.marks;
	}
	
	void displayDetails(){
		System.out.println(name);
		System.out.println(rollNo);
		System.out.println(marks);
	}
}
public class test1{
	public static void main(String[] args){
		
		double external=10.1;

		details studA = new details();
		studA.name="Martin";
		studA.rollNo=2886;
		studA.marks=89.9;

		studA.updateMarks(external);
		studA.displayDetails();

	
	}
}


