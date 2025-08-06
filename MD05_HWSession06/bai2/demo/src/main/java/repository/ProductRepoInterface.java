package repository;

import model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepoInterface {
    public List<Product> findAll();
}
