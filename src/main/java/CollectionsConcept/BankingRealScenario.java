package CollectionsConcept;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


//    Question 1 — High Balance Customer Report
//    Your Tech Lead gives you this requirement:
//    Requirements:
//            1. Use entrySet() to iterate through the HashMap.
//            2. Use getKey() to retrieve the account number.
//            3. Use getValue() to retrieve the CustomerEntity.
//            4. Use an if condition to check the balance.
//5. Print only customers whose balances are greater than $10,000.
public class BankingRealScenario {

    public static void main(String[] args) {
        Map<Long, CustomerEntity> accounts = new HashMap<>();
        accounts.put(1001L, new CustomerEntity(101L, "John", 50000));
        accounts.put(1002L, new CustomerEntity(102L, "David", 15000));
        accounts.put(1003L, new CustomerEntity(103L, "Vincent", 83000));
        accounts.put(1004L, new CustomerEntity(104L, "Michael", 25000));
        accounts.put(1005L, new CustomerEntity(105L, "Sarah", 30));
//        "We need to generate a report containing all bank accounts with balances greater than $10,000.
//        For each qualifying account, print the account number, customer ID, customer name, and account balance."
//        for (Long key : accounts.keySet()) {
            accounts.keySet().forEach(key -> {
            CustomerEntity customer = accounts.get(key);
            if (customer.getBalance() > 10000) {
                System.out.println("Accouunt Number : " + key +
                        " Account Balance : "
                        + customer.getBalance() +
                        " Customer Name : " +
                        customer.getName() +
                        " Customer ID : " + customer.getId());
            }
        });
        List<TransactionEntity> transactions = new ArrayList<>();
        transactions.add(new TransactionEntity("TXN101", 1001L, 500));
        transactions.add(new TransactionEntity("TXN102", 1002L, 1000));
        transactions.add(new TransactionEntity("TXN101", 1001L, 500));
        transactions.add(new TransactionEntity("TXN103", 1003L, 750));
        transactions.add(new TransactionEntity("TXN102", 1002L, 1000));
        transactions.add(new TransactionEntity("TXN104", 1004L, 200));
        Map<String, TransactionEntity> processedTransactions = new HashMap<>();
        for(TransactionEntity transaction : transactions){
            String gettingID= transaction.getTransactionId();
            if(processedTransactions.containsKey(gettingID)){
                System.out.println("Duplicated ID : " + gettingID);
            }else{
               processedTransactions.put(gettingID, transaction);
                System.out.println("Processing Transaction : " + gettingID);
            }
            System.out.println("Total Unique: " + processedTransactions.size());
        }
    }
}