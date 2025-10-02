public class EmployeeApp {
    public static void main(String[] args) {
        System.out.println("--- Java JDBC Employee Database Application ---");
        
        DBManager dbManager = new DBManager();

        // 1. C - CREATE (Add two new employees)
        System.out.println("\n--- Step 1: Adding New Employees (CREATE) ---");
        dbManager.addEmployee("Bob The Builder", "Project Manager", 95000.00);
        dbManager.addEmployee("Charlie Chaplin", "QA Tester", 60000.00);
        
        // 2. R - READ (View all employees)
        System.out.println("\n--- Step 2: Viewing All Employees (READ) ---");
        dbManager.viewAllEmployees();

        // **Assuming the newly added employees get IDs 2 and 3**
        // (ID assignment depends on the DB's current AUTO_INCREMENT value)

        // 3. U - UPDATE (Update one employee's salary)
        // Note: You might need to change the ID '2' if your database uses different IDs.
        int employeeIdToUpdate = 2; 
        double newSalary = 100000.00;
        System.out.println("\n--- Step 3: Updating Employee ID " + employeeIdToUpdate + " (UPDATE) ---");
        dbManager.updateEmployeeSalary(employeeIdToUpdate, newSalary);
        
        // 4. R - READ (View again to confirm update)
        System.out.println("\n--- Step 4: Confirming Update (READ) ---");
        dbManager.viewAllEmployees();
        
        // 5. D - DELETE (Delete one employee)
        // Note: You might need to change the ID '3' if your database uses different IDs.
        int employeeIdToDelete = 3;
        System.out.println("\n--- Step 5: Deleting Employee ID " + employeeIdToDelete + " (DELETE) ---");
        dbManager.deleteEmployee(employeeIdToDelete);

        // 6. R - READ (View final list)
        System.out.println("\n--- Step 6: Final Employee List (READ) ---");
        dbManager.viewAllEmployees();
        
        System.out.println("--- Application Finished ---");
    }
}
