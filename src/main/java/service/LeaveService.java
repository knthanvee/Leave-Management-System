/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;



import model.LeaveApplication;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LeaveService {
    private static final ArrayList<LeaveApplication> leaves = new ArrayList<>();
    private static int nextId = 1;

    public static String applyLeave(String name, String empId, String type,
                                    LocalDate from, LocalDate to, String reason) {
        if (name.isEmpty() || empId.isEmpty() || reason.isEmpty()
                || type == null || from == null || to == null) {
            return "Please fill in all fields.";
        }
        if (to.isBefore(from)) {
            return "To date cannot be before From date.";
        }
        leaves.add(new LeaveApplication(nextId++, name, empId, type, from, to, reason));
        return "OK";
    }

    public static List<LeaveApplication> getAllLeaves() {
        return leaves;
    }

    public static List<LeaveApplication> getLeavesByEmployee(String empId) {
        List<LeaveApplication> result = new ArrayList<>();
        for (LeaveApplication l : leaves) {
            if (l.getEmployeeId().equalsIgnoreCase(empId)) {
                result.add(l);
            }
        }
        return result;
    }

    public static void updateStatus(int id, String status) {
        for (LeaveApplication l : leaves) {
            if (l.getId() == id) {
                l.setStatus(status);
                return;
            }
        }
    }
}