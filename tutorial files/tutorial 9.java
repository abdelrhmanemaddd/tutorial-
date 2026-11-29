
package javaapplication203;

public class Employee {
    protected String name;
    protected double salary;
    
   public Employee(String name,double salary) {
       this.name=name;
       this.salary=salary;
   } 
   protected void displayinfo() {
       System.out.println("name is"+name);
       System.out.println("the salary is"+salary);
   }
}

public class Manager extends Employee {
    private String department;

    public Manager(String name, double salary,String department) {
        super(name, salary);
        this.department=department;
    }
    @Override
    public void displayinfo() {
        System.out.println("name is"+name);
        System.out.println("the salary is"+salary);
        System.out.println("department is "+department);
    }
    public String getdepartment() {
        return department;
    }
}
public class JavaApplication203 {

   
    public static void main(String[] args) {
Employee emp=new Manager("abdo",8000,"kofta");
emp.displayinfo();
if(emp instanceof Manager) {
    Manager m=(Manager) emp;
}
System.out.println("department is"+m.getdepartment());
    }
    
}
