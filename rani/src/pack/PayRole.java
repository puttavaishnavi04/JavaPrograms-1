interface Payable{
	double calculatePay();
	void processPay();
}
class Employee2 implements Payable{
	double salary;
	Employee2(double salary){this.salary=salary;}
	@Override
	public double calculatePay() {
		return salary / 12;
	}
	@Override
	public void processPay() {
		System.out.println("Crediting Rs."+calculatePay() + "to account");
	}
}


public class PayRole {

}
