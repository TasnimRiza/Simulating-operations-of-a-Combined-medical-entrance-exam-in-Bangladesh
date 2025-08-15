package sulthanatasnimriza.ms3;

public class ConfirmStatusData {
    private String studentId;
    private String transactionId;
    private String bankReceipt;

    public ConfirmStatusData(String studentId, String transactionId, String bankReceipt) {
        this.studentId = studentId;
        this.transactionId = transactionId;
        this.bankReceipt = bankReceipt;
    }

    public String getStudentId() { return studentId; }
    public String getTransactionId() { return transactionId; }
    public String getBankReceipt() { return bankReceipt; }
}
