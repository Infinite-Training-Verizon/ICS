package Infinite.ICS.ResponseDTO;


import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String itemName;

}