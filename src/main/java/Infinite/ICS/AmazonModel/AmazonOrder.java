package Infinite.ICS.AmazonModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "AmazonOrders", schema = "public")
@Getter
@Setter
@NoArgsConstructor
public class AmazonOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    // Many orders belong to one customer (FK -> amazon_customers.id)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    private AmazonCustomer customer;

    @Column(name = "product_name", length = 255)
    private String productName;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "order_date")
    private LocalDate orderDate;

    @Column(name = "status", length = 50)
    private String status;
}