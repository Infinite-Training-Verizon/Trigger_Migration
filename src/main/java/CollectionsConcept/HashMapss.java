package CollectionsConcept;

import java.util.HashMap;
import java.util.Map;

public class HashMapss {
    public static void main(String[] args) {
        HashMap<Integer, CustomerEntity> Customer = new HashMap<>();
        Customer.put(101, new CustomerEntity(1111l, "Simon", 23.43));
        Customer.put(102, new CustomerEntity(2222l, "Richard", 111.2));
        CustomerEntity cust = Customer.get(101);
        System.out.println(cust.getId());
        for (Integer key : Customer.keySet()) {
            CustomerEntity customer = Customer.get(key);
            System.out.println(customer.getId() + " " + customer.getName() + " " + customer.getBalance());
        }
            for(Map.Entry<Integer, CustomerEntity> entry : Customer.entrySet()) {
                Integer key = entry.getKey();
                CustomerEntity customer = entry.getValue();
                System.out.println(key + " " + customer.getBalance());
            }
////                for (Integer keys : Customer.keySet()) {
//                    Integer  ints= keys;
//                    System.out.println(ints);
                Customer.keySet().forEach(key -> System.out.println(key));
                }
            }

