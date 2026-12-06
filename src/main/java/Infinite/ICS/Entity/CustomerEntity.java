package Infinite.ICS.Entity;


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
    }

