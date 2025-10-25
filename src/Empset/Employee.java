package Empset;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Employee{

	     protected double salary;
	     public Employee(double salary)
	     {
	    	 this.salary=salary;
	     }
	     
	     public String toString()
	     {
	    	 return "Salary :"+salary;
	     }
	     
	    

	
		public int compareTo(Object o) {
			if(this.salary-((Employee)o).salary<0)
			{
				return 1;
			}
			else if(this.salary-((Employee)o).salary>0)
			{
				return -1;
			}
			else {
				return 0;
			}
		}
	
	
	

	public static void main(String[] args) {
//		Set<Employee> e=new TreeSet<>();
		Set<Employee> e=new TreeSet<>(new Empcomparator());
		
		
		
         e.add(new Employee(246490.87));
         e.add(new Employee(2473.87));
         e.add(new Employee(2000.87));
         e.add(new Employee(2490.57));
         e.add(new Employee(24690.8437));
         e.add(new Employee(2464));
         e.add(new Employee(24400000));
         
         for(Employee s:e)
         {
        	 System.out.println(s);
         }
	}



}
