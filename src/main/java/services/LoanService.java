package services;

public class LoanService {

  private CustomerRepository customerRepository;
    public int calculateLoan(int amount) {
        return amount * 2;
    }

    public int calculateInterest(int amount, int  rate) {
        return amount + 100;
    }
    public void pritingResult() {
        System.out.println("Loan Service is priting");
    }
}