package CollectionsConcept;

import Collections.Hashset;

import java.util.HashSet;

public class Sets {
    public static void main(String[] args) {
        HashSet<CustomerEntity> custInfo= new HashSet<>();
        custInfo.add(new CustomerEntity(123l,"Jared", 12.45));
        custInfo.add(new CustomerEntity(5632l,"Vincent", 32.54));
        custInfo.add(new CustomerEntity(5632l,"Vincent", 32.54));
        for(CustomerEntity cust:custInfo){
            System.out.println(cust.getId() +
                    " " + cust.getName() +
                    " " +  cust.getBalance());
        }
        System.out.println(custInfo.size());
    }
}
