package fixingims.ims.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class AddProductResponse {

    private String name;
    private String productId;
    private BigDecimal price;
    private int quantity;
    private String description;
    private String time;

}
