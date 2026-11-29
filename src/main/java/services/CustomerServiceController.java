package services;

public class CustomerServiceController {
    private LoanService loan;
    public CustomerServiceController(LoanService loan) {
        this.loan = loan;
    }

    public int getTotalLoan(int amount) {
        int loanAmount = loan.calculateLoan(amount);
        if (loanAmount <= 0) {
            System.out.println("Loan amount is zero");
        }
        return loanAmount;
    }
    public int getTotalInterest(int amount,  int rate) {
        int interest = loan.calculateInterest(amount, rate);
        loan.pritingResult();
        return interest;
    }

    public static void main(String[] args) {
        LoanService loan = new LoanService();
        CustomerServiceController customer = new CustomerServiceController(loan);
        int totalLoan = customer.getTotalLoan(3000);
        int totalInterest = customer.getTotalInterest(3000, 23);
        System.out.println("Total Loan: " + totalLoan);
        System.out.println("Total Interest: " + totalInterest);
    }
}