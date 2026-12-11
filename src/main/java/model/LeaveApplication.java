/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;



import java.time.LocalDate;

public class LeaveApplication {
    private int id;
    private String employeeName;
    private String employeeId;
    private String leaveType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String reason;
    private String status;

    public LeaveApplication(int id, String employeeName, String employeeId,
                            String leaveType, LocalDate fromDate,
                            LocalDate toDate, String reason) {
        this.id = id;
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason;
        this.status = "Pending";
    }

    public int getId() { return id; }
    public String getEmployeeName() { return employeeName; }
    public String getEmployeeId() { return employeeId; }
    public String getLeaveType() { return leaveType; }
    public LocalDate getFromDate() { return fromDate; }
    public LocalDate getToDate() { return toDate; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
