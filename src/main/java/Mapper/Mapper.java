package Mapper;

import data.models.Product;
import dtos.responses.ViewProductResponse;

public class Mapper {
    public  static ViewProductResponse createViewProductResponse(Product product){
        return ViewProductResponse.builder()
                .productId(product.getProductId())
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription())
                .quantity(product.getQuantity()).time(product.getTime()).build();
    }
}
