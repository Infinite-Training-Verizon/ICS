package Infinite.ICS.ResponseDTO;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
public class OrderRequest{
    private Long customerId;
    private String itemName;

}