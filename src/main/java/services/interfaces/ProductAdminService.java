package services.interfaces;

import dtos.requests.AddProductRequest;
import dtos.requests.DeleteProductRequest;
import dtos.requests.UpdateProductRequest;
import dtos.requests.ViewSingleProductRequest;
import dtos.responses.AddProductResponse;
import dtos.responses.UpdateProductResponse;
import dtos.responses.ViewProductResponse;

import java.util.List;

public interface ProductAdminService {

    AddProductResponse addProduct(AddProductRequest addProductRequest);
    UpdateProductResponse updateProduct(UpdateProductRequest updateProductRequest);
    List<ViewProductResponse> viewAllProducts ();
    ViewProductResponse viewSingleProduct(ViewSingleProductRequest request);
    void deleteAProduct(DeleteProductRequest deleteProductRequest);
}
