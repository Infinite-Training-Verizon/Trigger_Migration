//
//package Services;
//
//import java.util.logging.Logger;
//
//public class CustomerController {
//
//    private static final Logger logger =
//            Logger.getLogger(CustomerController.class.getName());
//
//    private final CustomerService customerService;
////    private CustomerEntity customer;
//    // Constructor injection
//    public CustomerController(CustomerService customerService){
//        this.customerService = customerService;
////        this.customer = customer;
//    }
//
//    // Login operation
//    public LoginResponse login(LoginRequest request) {
//
//        logger.info("Controller received login request");
//
//        return customerService.validateLogin(request);
//    }
//
////    // Customer details operation
////    public CustomerEntity getCustomer(CustomerEntity customer) {
////
////        logger.info("Controller received customer details request");
////
////        return customerService.getCustomerDetails(customer);
////    }
//
//
//        public static void main(String[] args) {
//
//            // Step 1: Create CustomerService object
//            CustomerService customerService = new CustomerService();
//
//            // Step 5: Create CustomerEntity
////            CustomerEntity customer = new CustomerEntity(
////                    101L,
////                    "John",
////                    "john@gmail.com"
////            );
//
//            // Step 2: Constructor injectionu
//            CustomerController controller = new CustomerController(customerService);
//
//            // Step 3: Create LoginRequest DTO
//            LoginRequest request = new LoginRequest("john@gmail.com", "john123");
//
//            // Step 4: Call login method
//            LoginResponse response = controller.login(request);
//
////            // Step 6: Get customer details
////            CustomerEntity details = controller.getCustomer(customer);
//
//            // Step 7: Print login response
//            System.out.println("Email: " + response.getEmail());
//            System.out.println("Message: " + response.getMessage());
//            System.out.println("Success: " + response.isSuccess());
//
//            // Step 8: Print customer details
////            System.out.println("Customer ID: " + details.getId());
////            System.out.println("Customer Name: " + details.getName());
////            System.out.println("Customer Email: " + details.getEmail());
//        }
//    }