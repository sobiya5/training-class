package sample;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.Scanner;

public class TreeSetExample {

public static void main(String[] args) {
	TreeSet<String> set = new TreeSet<String>();
	set.add("hershey");
	set.add("shey");
	set.add("abcd");
	set.add("java");
	System.out.println(set);

	//TreeSet<Employee> empset= new TreeSet<Employee>();
	//empset.add(new Employee(302,"react",7000));
	//empset.add(new Employee(102,"act",70000));
	//empset.add(new Employee(902,"act",1000));
	ArrayList<Employee> emplist= new ArrayList<Employee>();
	emplist.add(new Employee(302,"react",7000));
	emplist.add(new Employee(102,"jst",6000));
	emplist.add(new Employee(902,"act",1000));
	emplist.add(new Employee(201,"dancet",5000));
	Scanner sc = new Scanner(System.in);
	// ANOTHER CODEEEE
	Collections.sort(emplist);
	for(Employee emp : emplist)
	System.out.println(emplist);
	System.out.println();
	Collections.sort(emplist,(emp1,emp2)->{
		return emp1.getEmpname().compareTo(emp2.getEmpname());
	});
		Collections.sort(emplist,(emp1,emp2)->{
			return (int) (emp1.getSalary() - emp1.getSalary());
	});

	emplist.forEach(emp ->System.out.println(emp.getEmpname()+" "+ emp.getSalary()));
		
		//predicate
	List<Employee> salarywise = emplist.stream()
			.filter(e -> e.getSalary()>7000)
				.collect(Collectors.toList());
	//salarywise.forEach(System.out::println); 
	Optional<Employee> emp1 = emplist.stream().filter(e -> e.getCode()==201)
			.findFirst();
	try {
		System.out.println("enter employee code:");
		int intNumber = sc.nextInt();
		System.out.println("you enter:" + intNumber);
		Optional<Employee> emp2 = emplist.stream().filter(e -> e.getCode()==intNumber)
				.findFirst();
		if(emp2.isPresent())
			throw new Exception("Employee not found");
			System.out.println(emp2);
	}
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}
	
		
		
//if(!emp1.isPresent())	{ 
	//System.out.println("employee detail not found");
//	}
//else {
	//System.out.println(emp1.get());
	                             
}}
