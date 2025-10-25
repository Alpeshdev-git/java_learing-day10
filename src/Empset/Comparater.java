package Empset;

import java.util.Comparator;

class Empcomparator implements Comparator<Employee> {
	
	
	public Empcomparator() {

	}

	public int compare(Employee o1, Employee o2) {
		if(((Employee)o1).salary-((Employee)o2).salary<0)
			{
				return 1;
			}
			else if(((Employee)o1).salary-((Employee)o2).salary>0)
			{
				return -1;
			}
			else {
		   return 0;
	    }
	}
}
