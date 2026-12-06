package Services;
import java.util.logging.Logger;

public class CustomerService {

    private static final Logger logger = Logger.getLogger(CustomerService.class.getName());

    public LoginResponse validateLogin(LoginRequest request) {
        logger.info("Login validation started");
        if (request == null || request.getEmail() == null || request.getEmail().isBlank() || request.getPassword() == null || request.getPassword().isBlank()) {
            logger.warning("Login validation failed");
            return new LoginResponse(request == null ? null : request.getEmail(), "Invalid email or password input", false);
        } else {
            logger.info("Login input validation successful");
            return new LoginResponse(
                    request.getEmail(), "Input validation successful", true
            );
        }
    }
}

//    public CustomerEntity getCustomerDetails(CustomerEntity customer) {
//
//        logger.info("Fetching customer details");
//
//        return new CustomerEntity(customer.getId(),
//        customer.getName(),
//        customer.getEmail());
//    }
//}