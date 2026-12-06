package CollectionsConcept;

public class TransactionEntity {

    private String transactionId;
    private Long accountNumber;
    private double amount;

    public TransactionEntity(String transactionId,
                             Long accountNumber,
                             double amount) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }
}