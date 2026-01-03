package fixingims.ims.dtos.requests;

import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@AllArgsConstructor
public class UpdateProductRequest {
    private String name;
    private String fieldToUpdate;
    private int quantity;
    private String description;
    private BigDecimal price;
}
