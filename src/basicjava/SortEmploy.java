package basicjava;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee{

	
	String name;
	int age;
	int id;
	 Double salary;
	
	
	Employee(String name, int age, double salary, int id)
	
	{
		this.name = name;
		this.age = age;
		this.id = id;
		this.salary = salary;
	}
	
	  public String toString() {
	        //return name + " - " +  age +  id + " - $" + salary  ;
	        
	        
	    return    name + " - age: " + age + ", id: " + id + ", Salary: $" + salary;
	    }
           }

public class SortEmploy {

	public static void main(String[] args) {
		
		
		 List<Employee> employees = new ArrayList<>();
	        employees.add(new Employee("Alice", 30, 123, 75000));
	        employees.add(new Employee("Bob", 25, 124, 64000));
	        employees.add(new Employee("Charlie", 28, 125, 72000));

	 
	  // Sort by name
     employees.sort(Comparator.comparing(emp -> emp.name));
     System.out.println("Sorted by name:");
     employees.forEach(System.out::println);

     // Sort by age
     employees.sort(Comparator.comparingInt(emp -> emp.age));
     System.out.println("\nSorted by age:");
     employees.forEach(System.out::println);
     
     // sort by id
     employees.sort(Comparator.comparingInt(emp -> emp.id));
     System.out.println("\nSorted by age:");
     employees.forEach(System.out::println);
     
     
     // Sort by salary (descending)
     employees.sort(Comparator.comparingDouble(emp -> -emp.salary));
     System.out.println("\nSorted by salary (descending):");
     employees.forEach(System.out::println);
	
					  }
	  }


