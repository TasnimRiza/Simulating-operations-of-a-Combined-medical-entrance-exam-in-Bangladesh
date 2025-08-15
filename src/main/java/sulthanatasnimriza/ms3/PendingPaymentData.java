package sulthanatasnimriza.ms3;

import java.time.LocalDate;

public class PendingPaymentData {
    private String studentId;
    private String studentName;
    private double amount;
    private String status;
    private LocalDate date;

    public PendingPaymentData(String studentId, String studentName, double amount, String status, LocalDate date) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.amount = amount;
        this.status = status;
        this.date = date;
    }

    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public LocalDate getDate() { return date; }
}
