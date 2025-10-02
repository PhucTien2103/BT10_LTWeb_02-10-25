package vn.iotstar.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter; import lombok.Setter;

@Entity @Table(name="users")
@Getter @Setter
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email @NotBlank
    @Column(unique = true, nullable = false, length = 120)
    private String email;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String password;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String role; // USER / ADMIN

    @NotBlank
    private String fullName;

    private Boolean enabled = true;
}
