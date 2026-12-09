package Infinite.ICS.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SecondaryRow;

@Getter
@Setter
@AllArgsConstructor
public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
}
