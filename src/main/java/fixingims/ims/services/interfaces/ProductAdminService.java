package fixingims.ims.services.interfaces;

import fixingims.ims.dtos.requests.AddProductRequest;
import fixingims.ims.dtos.requests.DeleteProductRequest;
import fixingims.ims.dtos.requests.UpdateProductRequest;
import fixingims.ims.dtos.requests.ViewSingleProductRequest;
import fixingims.ims.dtos.responses.AddProductResponse;
import fixingims.ims.dtos.responses.DeleteProductResponse;
import fixingims.ims.dtos.responses.UpdateProductResponse;
import fixingims.ims.dtos.responses.ViewProductResponse;

import java.util.List;

public interface ProductAdminService {

    AddProductResponse addProduct(AddProductRequest addProductRequest);
    UpdateProductResponse updateProduct(UpdateProductRequest updateProductRequest);
    List<ViewProductResponse> viewAllProducts ();
    ViewProductResponse viewSingleProduct(ViewSingleProductRequest request);
    DeleteProductResponse deleteAProduct(DeleteProductRequest deleteProductRequest);
}
