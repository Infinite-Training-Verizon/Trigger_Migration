package CollectionsConcept;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankingUsingHashMap {
    public static void main(String[] args) {
        Map<Long, CustomerEntity> mapping = new HashMap<>();
        mapping.put(1001L, new CustomerEntity(1l, "Loura", 1000));
        mapping.put(1002l, new CustomerEntity(2l, "Claya", 2000));
        mapping.put(1003l, new CustomerEntity(3l, "Lila", 3000));
        // get all cuustomer details
        for (Map.Entry<Long, CustomerEntity> entry : mapping.entrySet()) {
            Long keys = entry.getKey();
            CustomerEntity customerEntity = entry.getValue();
            System.out.println(keys + " Banlance " + customerEntity.getBalance() +
                    "Account No " + customerEntity.getId() +
                    "Customer Name " + customerEntity.getName());
        }
        // Get one customer ID
        Long id = 1001l;
        CustomerEntity customerEntity = mapping.get(id);
        if (customerEntity != null) {
            System.out.println(" Banlance " + customerEntity.getBalance());
        } else {
            System.out.println(" Banlance not found");
        }

        List<CustomerEntity> lists = new ArrayList<>();
        lists.add(new CustomerEntity(212l, "simon", 12121));
        lists.add(new CustomerEntity(2212l, "Ruichard", 123231));
        lists.forEach(n -> System.out.println(n.getName() +
                " Banlance " + n.getBalance()));
    }
}
