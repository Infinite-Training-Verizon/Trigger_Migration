package CollectionsConcept;

import java.util.*;


public class ArrayListEntity {

    public static void main(String[] args) {
        List<CustomerEntity> customers = new ArrayList<>();
        customers.add(new CustomerEntity(101L, "John", 5000));
        customers.add(new CustomerEntity(102L, "David", 8000));
        customers.add(new CustomerEntity(103L, "Michael", 12000));
        customers.add(new CustomerEntity(104L, "David", 8000));
        customers.remove(0);
        customers.set(0, new CustomerEntity(190l, "asdfasd", 2122));

        CustomerEntity id = customers.get(1);
        System.out.println(id.getId());
        System.out.println(id.getName() + " " + id.getId() + " " + id.getId());
        for (CustomerEntity customer : customers) {
            System.out.println(customer.getId() + " " + customer.getName() + " " + customer.getBalance());
        }
        CustomerEntity cust = customers.get(1);
        System.out.println(cust.getName());
        for (CustomerEntity customer : customers) {
            System.out.println(customer.getId() + " " + customer.getName() + " " + customer.getBalance());
        }

        List<CustomerEntity> link = new LinkedList<>();
        link.add(new CustomerEntity(34222l, "Simon Richard", 3333));
        link.add(new CustomerEntity(333l, "David Richard", 4444));
        link.sort(Comparator.comparingDouble(CustomerEntity::getBalance).reversed());
        for (CustomerEntity customer : link) {
            System.out.println(customer.getId() + " " + customer.getName() + " " + customer.getBalance());
        }
        CustomerEntity gettingElement= link.getLast();
        System.out.println(gettingElement.getName());
    }
}