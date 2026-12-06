package Infinite.ICS.Services;

import Infinite.ICS.Entity.CustomerEntity;

import java.util.ArrayList;
import java.util.List;

public class arrayList {

    public class Main {
        public static void main(String[] args) {
            List<CustomerEntity> customers = new ArrayList<>();

            customers.add(new CustomerEntity(101L, "John", 5000));
            customers.add(new CustomerEntity(102L, "David", 8000));
            customers.add(new CustomerEntity(103L, "Michael", 12000));
            customers.add(new CustomerEntity(104L, "Robin", 12000));
            System.out.println(customers);
            for (CustomerEntity customer : customers) {
                System.out.println(
                        customer.getId() + " " +
                                customer.getName() + " " +
                                customer.getBalance()
                );
            }
        }
    }
}
