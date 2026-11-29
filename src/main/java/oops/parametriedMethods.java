package oops;

class LoanService {
    public int calculateLoan(int amount) {
        return amount * 2;
    }
    public String calculateLoanString(String firstName, String lastName) {
        return firstName + " " + lastName;
    }
}
class CustomerService {

    private LoanService loan;
    public CustomerService(LoanService loan) {
        this.loan = loan;
    }
    public int getLoan(int amount) {
        return loan.calculateLoan(amount);
    }
    public String getLoanString(String firstName, String lastName){
        return loan.calculateLoanString(firstName, lastName);
    }
}

public class parametriedMethods {

    public static void main(String[] args) {
        LoanService loan = new LoanService();
        CustomerService customer = new CustomerService(loan);
        int result = customer.getLoan(3000);
        System.out.println(result);
    }
}


