package Infinite.ICS.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

@Data
@Getter@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name ="Amazon_Customers")
public class AmazonCustomers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")@NotBlank
    private String firstName;

    @Column(name = "last_name")@NotBlank
    private String lastName;

    @Column(name = "email")
    @NotBlank
    private String email;

    @Column(name= "DOB")
    private String dateOfBirth;

}
