package Infinite.ICS.AmazonModelDTO;
import Infinite.ICS.AmazonModel.AmazonOrder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AmazonOrderDto(
        Long orderId,
        Long customerId, // only the ID, not the whole customer object (avoids the infinite loop)
        String productName,
        Integer quantity,
        BigDecimal price,
        LocalDate orderDate,
        String status
) {

    // Entity -> DTO
    public static AmazonOrderDto fromEntity(AmazonOrder order) {
        return new AmazonOrderDto(order.getOrderId(),
                order.getCustomer() != null ? order.getCustomer().getId() : null,
                order.getProductName(),
                order.getQuantity(),
                order.getPrice(),
                order.getOrderDate(),
                order.getStatus()
        );
    }
}