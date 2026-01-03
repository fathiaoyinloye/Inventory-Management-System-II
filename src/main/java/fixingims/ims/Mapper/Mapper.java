package fixingims.ims.Mapper;

import fixingims.ims.data.models.Product;
import fixingims.ims.dtos.responses.UpdateProductResponse;
import fixingims.ims.dtos.responses.ViewProductResponse;

public class Mapper {
    public  static ViewProductResponse createViewProductResponse(Product product){
        return ViewProductResponse.builder()
                .productId(product.getProductId())
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription())
                .quantity(product.getQuantity()).time(product.getTime()).build();
    }
    public  static UpdateProductResponse createUpdateProductResponse(Product product){
        return UpdateProductResponse.builder()
                .productId(product.getProductId())
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription())
                .quantity(product.getQuantity()).time(product.getTime()).build();
    }
}
