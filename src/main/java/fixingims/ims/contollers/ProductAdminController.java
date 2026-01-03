package fixingims.ims.contollers;


import fixingims.ims.dtos.requests.AddProductRequest;
import fixingims.ims.dtos.requests.DeleteProductRequest;
import fixingims.ims.dtos.requests.UpdateProductRequest;
import fixingims.ims.dtos.requests.ViewSingleProductRequest;
import fixingims.ims.exceptions.*;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import fixingims.ims.services.interfaces.ProductAdminService;

import static org.springframework.http.HttpStatus.*;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("/api/v1/productAdmin")
@AllArgsConstructor
public class ProductAdminController {
    private final ProductAdminService productAdminService;

    @PostMapping("/addProduct")
    public ResponseEntity<?> addProduct(@RequestBody AddProductRequest request) {
        try {
            return ResponseEntity.status(CREATED).body(productAdminService.addProduct(request));
        } catch (ProductAlreadyExistException e) {
            return ResponseEntity.status(BAD_REQUEST).body(e.getMessage());

        } catch (QuantityLessThanZeroException | PriceCannotBeLessThanOneException e) {
            return ResponseEntity.status(NOT_ACCEPTABLE).body(e.getMessage());

        } catch (EmptyDescriptionException |  EmptyNameException e) {
            return ResponseEntity.status(UNAUTHORIZED).body(e.getMessage());

        }

    }

    @GetMapping("/viewAllProducts")
    public ResponseEntity<?> viewAllProducts() {
        try {
            return ResponseEntity.status(OK).body(productAdminService.viewAllProducts());
        } catch (NoProductException e) {
            return ResponseEntity.status(BAD_REQUEST).body(e.getMessage());

        }
    }

    @GetMapping("/viewSingleProduct")
    public ResponseEntity<?> viewSingleProduct(@RequestBody ViewSingleProductRequest request) {
        try {
            return ResponseEntity.status(OK).body(productAdminService.viewSingleProduct(request));
        } catch (ProductDoesNotExistException e) {
            return ResponseEntity.status(BAD_REQUEST).body(e.getMessage());

        }
    }

    @DeleteMapping ("/deleteAProduct")
    public ResponseEntity<?> deleteAProduct(@RequestBody DeleteProductRequest deleteProductRequest) {
        try {
           return ResponseEntity.status(OK).body( productAdminService.deleteAProduct(deleteProductRequest));
        }catch (ProductDoesNotExistException e){
            return ResponseEntity.status(BAD_REQUEST).body(e.getMessage());

        }
    }
    @PostMapping("/updateProduct")
    public ResponseEntity<?> updateProduct(@RequestBody UpdateProductRequest request) {
        try {
            return ResponseEntity.status(CREATED).body(productAdminService.updateProduct(request));
        } catch (ProductDoesNotExistException e) {
            return ResponseEntity.status(BAD_REQUEST).body(e.getMessage());

        } catch (QuantityLessThanZeroException | PriceCannotBeLessThanOneException e) {
            return ResponseEntity.status(NOT_ACCEPTABLE).body(e.getMessage());

        } catch (EmptyDescriptionException |  EmptyNameException e) {
            return ResponseEntity.status(UNAUTHORIZED).body(e.getMessage());

        }

    }


}
