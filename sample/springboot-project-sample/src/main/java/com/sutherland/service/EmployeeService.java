package com.sutherland.service;

import java.util.List;
import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.sutherland.beans.Employee;

@Service
public class EmployeeService {
    static List<Employee> emplist;
    static {
    	emplist = Arrays.asList(new Employee(302,"react.js",700),
    			new Employee(102,"soo",599),
    			new Employee(103,"zoo",599),
    			new Employee(104,"joo",599));
    }
 public List<Employee>getEmployeeList(){
	 return emplist;
 }
}
