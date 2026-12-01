class holder{
	String acntHolder;
	long acntNo;
	double balance;

	static  int totalAcnts;

	double deposit(double depo){
		this.balance=this.balance+depo;
		return this.balance;
	}

	double withdraw(double cash){
		this.balance=this.balance-cash;
		return this.balance;
	}
	
	double calInterest(){
		return 0.05*balance;
	}

	void display(){
		System.out.println("Account-Holder : " +acntHolder);
		System.out.println("Account-Number : " +acntNo);
		System.out.println("Account-Balance : " +balance);
		System.out.println("Interest is : "+calInterest());
	
	}
}

public class bankAct{
	public static void main(String args[]){
		holder user1= new holder();
		holder user2= new holder();
		holder user3= new holder();
	
	user1.acntHolder="steve";
	user1.acntNo=789651;
	user1.balance=7555;

	user1.deposit(45);
	user1.withdraw(600);
	user1.calInterest();
	user1.display();

	System.out.println("===== ====== ======");

	user2.acntHolder="tony";
        user2.acntNo=789652;
        user2.balance=9999;

        user2.deposit(1);
        user2.withdraw(5000);
        user2.calInterest();
        user2.display();

	System.out.println("===== ====== ======");
	
	user3.acntHolder="Peter";
        user3.acntNo=789653;
        user3.balance=2000;

        user3.deposit(8000);
        user3.withdraw(1);
        user3.calInterest();
        user3.display();

	}
} 
