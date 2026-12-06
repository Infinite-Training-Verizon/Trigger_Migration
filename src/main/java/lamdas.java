import CollectionsConcept.CustomerEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class lamdas {
    public static void main(String[] args) {
        List<CustomerEntity> accounts = new ArrayList<>();
        accounts.add(new CustomerEntity(101L, "John", 50000));
        accounts.add(new CustomerEntity(102L, "David", 15000));
        accounts.add(new CustomerEntity(103L, "Vincent", 83000));
        accounts.add(new CustomerEntity(104L, "Michael", 25000));
        accounts.add(new CustomerEntity(105L, "Sarah", 30));
        for(CustomerEntity account : accounts ){
            System.out.println(account.getId());
        }
        accounts.forEach((n )->System.out.println(n.getBalance()));

    }
}
