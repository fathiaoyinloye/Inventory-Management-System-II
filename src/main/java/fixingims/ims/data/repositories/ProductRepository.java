package fixingims.ims.data.repositories;

import fixingims.ims.data.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Product findProductByName(String name);
    Product findProductByProductId(String id);
}
