package Testingwork;
class Employee {

 
 private String name;
 private int idNumber;
 private String department;
 private double salary;


 public void setName(String name) {
     this.name = name;
 }

 public void setIdNumber(int idNumber) {
     this.idNumber = idNumber;
 }

 public void setDepartment(String department) {
     this.department = department;
 }

 public void setSalary(double salary) {
     this.salary = salary;
 }

 
 public String getName() {
     return name;
 }

 public int getIdNumber() {
     return idNumber;
 }

 public String getDepartment() {
     return department;
 }

 public double getSalary() {
     return salary;
 }
}



public class EmployeeTest {

 public static void main(String[] args) {

    
     Employee emp1 = new Employee();
     emp1.setName("John Smith");
     emp1.setIdNumber(101);
     emp1.setDepartment("IT");
     emp1.setSalary(55000.50);

     
     Employee emp2 = new Employee();
     emp2.setName("Sarah Johnson");
     emp2.setIdNumber(102);
     emp2.setDepartment("HR");
     emp2.setSalary(48000.75);

     
     System.out.println("Employee 1 Details:");
     System.out.println("Name: " + emp1.getName());
     System.out.println("ID: " + emp1.getIdNumber());
     System.out.println("Department: " + emp1.getDepartment());
     System.out.println("Salary: " + emp1.getSalary());

     System.out.println("---------------------------");

    
     System.out.println("Employee 2 Details:");
     System.out.println("Name: " + emp2.getName());
     System.out.println("ID: " + emp2.getIdNumber());
     System.out.println("Department: " + emp2.getDepartment());
     System.out.println("Salary: " + emp2.getSalary());
 }
}
