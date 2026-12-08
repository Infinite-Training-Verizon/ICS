package Infinite.ICS.Entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name ="Customer")
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonPropertyOrder
    private Long id;

    @Column(name = "Customer_Name")
    private String CustomerName;

    @Column(name = "Branch")
    private String branch;

    @Column(name = "Balance")
    private double balance;

    @Column(name = "Account_Number")
    private long accountNumber;
}
