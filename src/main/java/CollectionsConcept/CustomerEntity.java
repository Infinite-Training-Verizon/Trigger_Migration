package CollectionsConcept;

import java.util.Objects;

public class CustomerEntity {

    private Long id;
    private String name;
    private double balance;

    public CustomerEntity(Long id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }
    @Override
    public boolean equals(Object obj) {
        System.out.println("equals() method called");
        if (this == obj) {
            return true;
        }else if (!(obj instanceof CustomerEntity)) {
            return false;
        }
        CustomerEntity other = (CustomerEntity) obj;
        return Objects.equals(this.id, other.id);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}


