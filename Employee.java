import java.util.*;
import java.io.*;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("------------------");
    }
}

public class EmployeeManagement {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            if (id <= 0 || salary < 0 || name.trim().isEmpty()
                    || department.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid employee details");
            }

            Employee e = new Employee(id, name, department, salary);

            employees.add(e);

            // Save employee details to file
            FileWriter fw = new FileWriter("employee.txt", true);

            fw.write(id + "," + name + "," + department + "," + salary + "\n");

            fw.close();

            System.out.println("\nEmployee saved successfully!");

            // Load employee details from file
            BufferedReader br = new BufferedReader(
                    new FileReader("employee.txt"));

            String line;

            System.out.println("\nEmployee Records:");

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Employee emp = new Employee(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    Double.parseDouble(data[3])
                );

                emp.display();
            }

            br.close();

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter correct data type.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number in employee file.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("File handling error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
