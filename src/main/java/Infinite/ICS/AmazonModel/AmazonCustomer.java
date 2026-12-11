package Infinite.ICS.AmazonModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "amazon_customers", schema = "public")
@Getter
@Setter
@NoArgsConstructor
public class AmazonCustomer {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "dob", length = 255)
    private String dob; // varchar in the database, so String here

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "first_name", length = 255)
    private String firstName;

    @Column(name = "last_name", length = 255)
    private String lastName;

    // Optional: lets you do customer.getOrders()
    @OneToMany(mappedBy = "customer")
    private List<AmazonOrder> orders = new ArrayList<>();
}