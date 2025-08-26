package core.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import core.Student;

public class CustomerMain {
	public static void main(String []args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("Annotationbased.xml");
		Customer cust = ctx.getBean("cust",Customer.class);
		System.out.println(cust.getCode()+ " "+ cust.getCustName()+""+ cust.getAddress().getCity());

}}

