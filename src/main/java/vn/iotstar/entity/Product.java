package vn.iotstar.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Getter; import lombok.Setter;

@Entity @Table(name="products")
@Getter @Setter
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotNull @DecimalMin("0.0")
    private BigDecimal price;

    @ManyToOne @JoinColumn(name="category_id")
    @NotNull
    private Category category;
}
