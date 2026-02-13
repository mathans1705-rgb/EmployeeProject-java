package EmployeeDetails;

import java.util.Scanner;
import PersonalDetails.Personal;
import OfficialDetails.Official;

public class Employee {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        Personal p = new Personal();
        Official o = new Official();

        while(true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert");
            System.out.println("2. Display");
            System.out.println("3. Update Name");
            System.out.println("4. Update Age");
            System.out.println("5. Update City");
            System.out.println("6. Update Designation");
            System.out.println("7. Update Salary");
            System.out.println("8. Delete Employee");
            System.out.println("9. Exit");
            System.out.print("Choose Option: ");

            int ch = sc.nextInt();

            switch(ch) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    System.out.print("City: ");
                    String city = sc.next();

                    System.out.print("Designation: ");
                    String desig = sc.next();

                    System.out.print("Experience: ");
                    double exp = sc.nextDouble();

                    System.out.print("Salary: ");
                    double sal = sc.nextDouble();

                    p.insert(id, name, age, city);
                    o.insert(id, name, desig, exp, sal);

                    System.out.println("Employee Inserted Successfully!");
                    break;

                case 2:
                    p.read();
                    o.read();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int nid = sc.nextInt();
                    System.out.print("Enter New Name: ");
                    String newName = sc.next();

                    p.updateName(nid, newName);
                    o.updateName(nid, newName);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int aid = sc.nextInt();
                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();

                    p.updateAge(aid, newAge);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int cid = sc.nextInt();
                    System.out.print("Enter New City: ");
                    String newCity = sc.next();

                    p.updateCity(cid, newCity);
                    break;

                case 6:
                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();
                    System.out.print("Enter New Designation: ");
                    String newDes = sc.next();

                    o.updateDesignation(did, newDes);
                    break;

                case 7:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter New Salary: ");
                    double newSal = sc.nextDouble();

                    o.updateSalary(sid, newSal);
                    break;

                case 8:
                    System.out.print("Enter ID to Delete: ");
                    int delId = sc.nextInt();

                    o.delete(delId);
                    p.delete(delId);

                    System.out.println("Employee Deleted Successfully!");
                    break;

                case 9:
                    System.out.println("Exiting Program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
