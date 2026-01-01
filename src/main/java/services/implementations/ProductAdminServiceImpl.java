package services.implementations;

import Mapper.Mapper;
import data.models.Product;
import data.repositories.ProductRepository;
import dtos.requests.AddProductRequest;
import dtos.requests.DeleteProductRequest;
import dtos.requests.UpdateProductRequest;
import dtos.requests.ViewSingleProductRequest;
import dtos.responses.AddProductResponse;
import dtos.responses.UpdateProductResponse;
import dtos.responses.ViewProductResponse;
import exceptions.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import services.interfaces.ProductAdminService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class ProductAdminServiceImpl implements ProductAdminService {
    private final ProductRepository productRepository;

    @Override
    public AddProductResponse addProduct(AddProductRequest addProductRequest) {
        validateAllAddProduct(addProductRequest);
        Product product = Product.builder().name(addProductRequest.getName()).description(addProductRequest.getDescription()).quantity(addProductRequest.getQuantity()).build();
        product.setProductId();
        productRepository.save(product);
        return new AddProductResponse(product.getName(), product.getPrice(), product.getQuantity(),product.getProductId(), createDate());
    }

    @Override
    public UpdateProductResponse updateProduct(UpdateProductRequest updateProductRequest) {
        return null;
    }

    @Override
    public List<ViewProductResponse> viewAllProducts() {
        if(productRepository.count() == 0) throw new NoProductException();
        List<Product> products = productRepository.findAll();
        List<ViewProductResponse> responses = new ArrayList<>();
        for (Product product : products){
            ViewProductResponse response = Mapper.createViewProductResponse(product);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public ViewProductResponse viewSingleProduct(ViewSingleProductRequest request) {
        Product product = validateProduct(request.getName());

        return Mapper.createViewProductResponse(product);
    }


    @Override
    public void deleteAProduct(DeleteProductRequest deleteProductRequest) {
        Product product = validateProduct(deleteProductRequest.getName());
        productRepository.delete(product);

    }

    private Product validateProduct(String name){
        Product product = productRepository.findProductByName(name);
        if(product == null) throw new ProductDoesNotExistException();
        return product;
    }



    private void validatePrice(BigDecimal price){
        if (price.compareTo(BigDecimal.ONE) < 0) throw new PriceCannotBeLessThanOneException();
    }

    private void validateInput(String name){if(name.isEmpty() || name.charAt(0) == ' ') throw new EmptyInputException();}

    private void validateQuantity(int quantity){if(quantity < 1 ) throw new QuantityLessThanOneException();}


    private String createDate(){
        LocalDateTime dateTime =  LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("E, MM-yyyy HH:mm");
        return dateTime.format(format);
    }
    private void validateAllAddProduct(AddProductRequest addProductRequest){
        if (productRepository.findProductByName(addProductRequest.getName()) != null) throw new ProductAlreadyExistException();
        validatePrice(addProductRequest.getPrice());
        validateInput(addProductRequest.getName());
        validateInput(addProductRequest.getDescription());
        validateQuantity(addProductRequest.getQuantity());
    }

}


