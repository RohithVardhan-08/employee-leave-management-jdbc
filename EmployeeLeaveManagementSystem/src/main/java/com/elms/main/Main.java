package com.elms.main;

import com.elms.dao.EmployeeDAO;
import com.elms.dao.LeaveDAO;
import com.elms.model.Employee;
import com.elms.model.Leave;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO employeeDAO = new EmployeeDAO();
        LeaveDAO leaveDAO = new LeaveDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EMPLOYEE LEAVE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Apply for Leave");
            System.out.println("4. View All Leaves");
            System.out.println("5. Update Leave Status");
            System.out.println("6. View Leaves for an Employee");
            System.out.println("7. Delete Employee");
            System.out.println("8. Delete Leave");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    Employee emp = new Employee();
                    System.out.print("Enter name: ");
                    emp.setName(sc.nextLine());
                    System.out.print("Enter department: ");
                    emp.setDepartment(sc.nextLine());
                    System.out.print("Enter email: ");
                    emp.setEmail(sc.nextLine());
                    System.out.print("Enter phone: ");
                    emp.setPhone(sc.nextLine());

                    boolean empAdded = employeeDAO.addEmployee(emp);
                    System.out.println(empAdded ? "✅ Employee added!" : "❌ Failed to add employee.");
                    break;

                case 2:
                    List<Employee> employees = employeeDAO.getAllEmployees();
                    System.out.println("\n📋 All Employees:");
                    for (Employee e : employees) {
                        System.out.println("ID: " + e.getId());
                        System.out.println("Name: " + e.getName());
                        System.out.println("Department: " + e.getDepartment());
                        System.out.println("Email: " + e.getEmail());
                        System.out.println("Phone: " + e.getPhone());
                        System.out.println("---------------");
                    }
                    break;

                case 3:
                    Leave leave = new Leave();
                    System.out.print("Enter employee ID: ");
                    leave.setEmployeeId(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter start date (YYYY-MM-DD): ");
                    leave.setStartDate(Date.valueOf(sc.nextLine()));
                    System.out.print("Enter end date (YYYY-MM-DD): ");
                    leave.setEndDate(Date.valueOf(sc.nextLine()));
                    System.out.print("Enter reason: ");
                    leave.setReason(sc.nextLine());
                    leave.setStatus("Pending");

                    boolean leaveAdded = leaveDAO.addLeave(leave);
                    System.out.println(leaveAdded ? "✅ Leave applied!" : "❌ Failed to apply leave.");
                    break;

                case 4:
                    List<Leave> allLeaves = leaveDAO.getAllLeaves();
                    System.out.println("\n📋 All Leaves:");
                    for (Leave l : allLeaves) {
                        System.out.println("Leave ID: " + l.getLeaveId());
                        System.out.println("Employee ID: " + l.getEmployeeId());
                        System.out.println("Start Date: " + l.getStartDate());
                        System.out.println("End Date: " + l.getEndDate());
                        System.out.println("Reason: " + l.getReason());
                        System.out.println("Status: " + l.getStatus());
                        System.out.println("---------------");
                    }
                    break;

                case 5:
                    System.out.print("Enter Leave ID: ");
                    int leaveId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new status (Approved/Rejected): ");
                    String status = sc.nextLine();
                    boolean updated = leaveDAO.updateLeaveStatus(leaveId, status);
                    System.out.println(updated ? "✅ Leave status updated!" : "❌ Failed to update leave status.");
                    break;

                case 6:
                    System.out.print("Enter Employee ID to view leaves: ");
                    int empId = sc.nextInt();
                    List<Leave> empLeaves = leaveDAO.getLeavesByEmployeeId(empId);
                    System.out.println("\n📋 Leaves for Employee ID " + empId + ":");
                    for (Leave l : empLeaves) {
                        System.out.println("Leave ID: " + l.getLeaveId());
                        System.out.println("Start Date: " + l.getStartDate());
                        System.out.println("End Date: " + l.getEndDate());
                        System.out.println("Reason: " + l.getReason());
                        System.out.println("Status: " + l.getStatus());
                        System.out.println("---------------");
                    }
                    break;

                case 7:
                    System.out.print("Enter Employee ID to delete: ");
                    int deleteEmpId = sc.nextInt();
                    boolean empDeleted = employeeDAO.deleteEmployee(deleteEmpId);
                    System.out.println(empDeleted ? "🗑️ Employee deleted!" : "⚠️ Failed to delete employee.");
                    break;

                case 8:
                    System.out.print("Enter Leave ID to delete: ");
                    int deleteLeaveId = sc.nextInt();
                    boolean leaveDeleted = leaveDAO.deleteLeave(deleteLeaveId);
                    System.out.println(leaveDeleted ? "🗑️ Leave deleted!" : "⚠️ Failed to delete leave.");
                    break;

                case 9:
                    System.out.println("👋 Exiting. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }
}
