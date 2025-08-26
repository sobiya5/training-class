package sample;
import java.util.ArrayList;
public class main {
	public static void main(String[]args) {
	ArrayList<Employee> emplist	= new ArrayList<Employee>();
	emplist.add(new Employee(101,"sobi",500000));
	emplist.add(new Employee(102,"zobi",600000));
	for(Employee emp : emplist)
		System.out.println(emp.getCode()+" "+ emp.getEmpname()+ " "+ emp.getSalary());

}
}
