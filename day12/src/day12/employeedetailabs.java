package day12;
import java.util.*;
abstract class employe
{
	protected String name;
	protected int empid;
	protected  double salary;
	public employe(String name,int empid,double salary)
	{
		this.name=name;
		this.empid=empid;
		this.salary=salary;
	}
	public abstract double calculate();
	public void disdetail()
	{
		System.out.printf("%d %s",empid,name);
	}
	
}
class manager extends employe
{
	public manager(String name,int empid,double salary)
	{
	super(name,empid,salary);
}

public double calculate()
{
	return salary + (0.20*salary);
}
}
class develop extends employe
{
	public develop(String name,int empid,double salary)
{
	super(name,empid,salary);
}

public double calculate()
{
	return salary + (0.10*salary);
}
}
class intern extends employe
{
	public intern(String name,int empid,double salary)
{
	super(name,empid,salary);
}

public double calculate()
{
	return salary;
}
}
public class employeedetailabs {
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("no of employees; ");
		int s=sc.nextInt();
		sc.nextLine();
		List<employe> employee=new ArrayList<>();
		for(int i=0;i<s;i++)
		{
			System.out.println("enter id");
			int empid=sc.nextInt();
			System.out.println("enter name");
			String name=sc.next();
			System.out.println("enter salaey");
			double salary=sc.nextDouble();
			System.out.println("enter role");
			String role=sc.next();
			employe emp=null;
		switch(role)
		{
		case "manager":
				emp= new manager(name,empid,salary);
				break;
			
		case "developer":
			   emp= new develop(name,empid,salary);
			   break;
		case "intern":
		       emp= new develop(name,empid,salary);
		       break;
		 default:
			 System.out.println("invalid role");
			 continue;
		}
		employee.add(emp);
		}
		for(employe emp:employee)
		{
			emp.disdetail();
			String role="";
			if(emp instanceof manager)
			{
				role="manager";
			}
			else if(emp instanceof develop)
			{
				role="developer";
			}
			else if(emp instanceof intern)
			{
				role="intern";
			}
			System.out.printf("%s %.1f\n",role,emp.calculate());
			
		}
				
	
		
		
	}

}
