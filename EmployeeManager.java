package emplyeeRecods;

import java.util.*;

public class EmployeeManager implements EmployeeOps {

    HashMap<Integer, String> hashMap = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    // Add Employee
    public void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            hashMap.put(id, name);
            System.out.println("Employee Added Successfully");

        } catch (Exception e) {
            System.out.println("Invalid Input");
            sc.nextLine();
        }
    }

    // Display Employees
    public void displayEmployees() {
        if (hashMap.isEmpty()) {
            System.out.println("No Records Found");
            return;
        }
        System.out.println("Employee Records: " + hashMap);
    }

    // Search Employee
    public void searchEmployee() {
        System.out.print("Enter Employee ID to Search: ");
        int id = sc.nextInt();

        if (hashMap.containsKey(id))
            System.out.println("Employee Name: " + hashMap.get(id));
        else
            System.out.println("Employee Not Found");
    }

    // Remove Employee
    public void removeEmployee() {
        System.out.print("Enter Employee ID to Remove: ");
        int id = sc.nextInt();

        if (hashMap.remove(id) != null)
            System.out.println("Employee Removed");
        else
            System.out.println("Employee Not Found");
    }

    // Demonstrate HashMap, Hashtable, TreeMap
    public void demoMaps() {
        try {
            System.out.println("\n--- HashMap Demo ---");
            hashMap.put(null, "NullKeyAllowed");
            hashMap.put(100, null);
            System.out.println("HashMap: " + hashMap);

            System.out.println("\n--- Hashtable Demo ---");
            Hashtable<Integer, String> ht = new Hashtable<>();
            ht.put(1, "Employee1");
            System.out.println("Hashtable: " + ht);

            System.out.println("\n--- TreeMap Demo ---");
            TreeMap<Integer, String> tm = new TreeMap<>();
            tm.putAll(hashMap);
            tm.remove(null); // TreeMap does not allow null key
            System.out.println("TreeMap (Sorted): " + tm);

        } catch (Exception e) {
            System.out.println("Exception: " + e);
        }
    }

    public static void main(String[] args) {

        EmployeeManager em = new EmployeeManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- EMPLOYEE MENU -----");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Remove Employee");
            System.out.println("5. Map Demonstration");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: em.addEmployee(); break;
                case 2: em.displayEmployees(); break;
                case 3: em.searchEmployee(); break;
                case 4: em.removeEmployee(); break;
                case 5: em.demoMaps(); break;
                case 6: System.out.println("Exiting Program"); break;
                default: System.out.println("Invalid Choice");
            }

        } while (choice != 6);
    }
}
