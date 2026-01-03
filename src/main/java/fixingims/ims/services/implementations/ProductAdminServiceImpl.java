package fixingims.ims.services.implementations;

import fixingims.ims.Mapper.Mapper;
import fixingims.ims.data.models.Product;
import fixingims.ims.data.repositories.ProductRepository;
import fixingims.ims.dtos.requests.AddProductRequest;
import fixingims.ims.dtos.requests.DeleteProductRequest;
import fixingims.ims.dtos.requests.UpdateProductRequest;
import fixingims.ims.dtos.requests.ViewSingleProductRequest;
import fixingims.ims.dtos.responses.AddProductResponse;
import fixingims.ims.dtos.responses.DeleteProductResponse;
import fixingims.ims.dtos.responses.UpdateProductResponse;
import fixingims.ims.dtos.responses.ViewProductResponse;
import fixingims.ims.exceptions.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import fixingims.ims.services.interfaces.ProductAdminService;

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
        Product product = Product.builder().name(addProductRequest.getName()).description(addProductRequest.getDescription()).quantity(addProductRequest.getQuantity()).price(addProductRequest.getPrice()).time(createDate()).build();
        product.setProductId();
        productRepository.save(product);
        return new AddProductResponse(product.getName(),product.getProductId(), product.getPrice(), product.getQuantity(),product.getDescription(), createDate());
    }

    @Override
    public UpdateProductResponse updateProduct(UpdateProductRequest updateProductRequest) {
        Product product = setUpdateFields(updateProductRequest);
        productRepository.save(product);
        return Mapper.createUpdateProductResponse(product);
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
    public DeleteProductResponse deleteAProduct(DeleteProductRequest deleteProductRequest) {
        Product product = validateProduct(deleteProductRequest.getName());
        validateProductQuantity(product);
        productRepository.delete(product);
        return  new DeleteProductResponse( product.getName() + "deleted successfully");
    }

    private Product validateProduct(String name){
        Product product = productRepository.findProductByName(name);
        if(product == null) throw new ProductDoesNotExistException();
        return product;
    }



    private void validatePrice(BigDecimal price){
        if (price.compareTo(BigDecimal.ONE) < 0) throw new PriceCannotBeLessThanOneException();
    }

    private void validateDescription(String description){if(description.isEmpty() || description.charAt(0) == ' ') throw new EmptyDescriptionException();}

    private void validateQuantity(int quantity){if(quantity < 0 ) throw new QuantityLessThanZeroException();}


    private String createDate(){
        LocalDateTime dateTime =  LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("E, MM-yyyy HH:mm");
        return dateTime.format(format);
    }
    private void validateAllAddProduct(AddProductRequest addProductRequest){
        if (productRepository.findProductByName(addProductRequest.getName()) != null) throw new ProductAlreadyExistException();
        validatePrice(addProductRequest.getPrice());
        validateName(addProductRequest.getName());
        validateDescription(addProductRequest.getDescription());
        validateQuantity(addProductRequest.getQuantity());
    }

    private void validateProductQuantity(Product product){
        if(product.getQuantity() > 0) throw new QuantityIsGreaterThanZeroException();


    }

    private void validateName(String name){
        if(name == null || name.isEmpty()) throw new EmptyNameException();
    }

        private Product setUpdateFields(UpdateProductRequest request){
        Product product = productRepository.findProductByName(request.getName());
        if(product == null) throw  new ProductDoesNotExistException();
        switch (request.getFieldToUpdate()){
            case "description" -> {
                            validateDescription(request.getDescription());
                            product.setDescription(request.getDescription());}
            case "name" -> {
                            validateName(request.getName());
                            product.setName(request.getName());}
            case "price" ->{
                            validatePrice(request.getPrice());
                            product.setPrice(request.getPrice());}
            case "quantity" -> {
                            validateQuantity(request.getQuantity());
                            product.setQuantity(request.getQuantity());}
            default -> throw new InvalidInputException();
        }
        return product;
    }
}


