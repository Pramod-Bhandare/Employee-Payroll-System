package Opps_Projects_01;

//import java.util.ArrayList;
import java.util.*;
class Employee_Payroll_System{
    public static void main(String[]args){

        PayrollSystem p = new PayrollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("Vishal", 1 , 70000.0);
        PartTimeEmployee emp2 = new PartTimeEmployee("Ajay", 2, 200, 500.0);
        p.addEmployee(emp1);
        p.addEmployee(emp2);
        System.out.println("Initional Employee Details");
        p.DisplayEmployeeDetails();
        System.out.println("Removing Employee...........!");
        p.removeEmployee(1);
        System.out.println("Remaining Employee Details");
        p.DisplayEmployeeDetails();
        System.out.println("Removed Employed Details ");
        p.DisplayRemovedEmployeeDetails();
    }
}

abstract class Employee{
    private String name;
    private int id;
    public Employee(String name ,int id){
        this.name = name ;
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public abstract double calculateSalary();

    public String toString(){
        return  "Employee [name=" + name + ", id=" + id + ", salary=" + calculateSalary() + "]";

    }
}
class FullTimeEmployee extends Employee{
    private double salary;

    public FullTimeEmployee(String name , int id , double salary){
        super(name , id );
        this.salary = salary;

    }
    public double calculateSalary(){
        return salary;
    }
}

class PartTimeEmployee extends Employee
{
    private int workingHour;
    private double hourlyRate;
    public PartTimeEmployee(String name , int id , int workingHour , double hourlyRate){
        super(name , id);
        this.workingHour = workingHour;
        this.hourlyRate = hourlyRate;
    }
    public double calculateSalary(){
        return workingHour*hourlyRate;
    }
}

class PayrollSystem {
    private ArrayList<Employee>EmployeeList;
    private ArrayList<Employee>RemovedEmployeeList;

    public PayrollSystem(){
        EmployeeList = new ArrayList<>();
        RemovedEmployeeList = new ArrayList<>();
    }
    public void addEmployee(Employee employee){
        EmployeeList.add(employee);
    }
    public void removeEmployee(int id){
        Employee employeetoRemove = null;
        for(Employee employee : EmployeeList){
            if(employee.getId() == id){
                employeetoRemove = employee;
                break;
            }
        }
        if(employeetoRemove!=null){
            EmployeeList.remove(employeetoRemove);
            RemovedEmployeeList.add(employeetoRemove);
        }
    }

    public void DisplayEmployeeDetails(){
        for(Employee employee : EmployeeList){
            System.out.println(employee + " ");
        }
    }
    public void DisplayRemovedEmployeeDetails(){
        if(RemovedEmployeeList.isEmpty()){
            System.out.println("No employee has been removed! ");
        }else{
            // System.out.println("removed Employee Details");
            for(Employee employee : RemovedEmployeeList){
                System.out.println(employee + " ");
            }
        }
    }
}





