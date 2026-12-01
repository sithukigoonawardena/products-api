package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class ProductService {


    //Data structure to Store
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    //Getting all Products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    //Get product by ID
    public Optional<Product> getProductById(Long id){
        return repository.findById(id);

    }

    //Adding product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    //Delete product
    public void deleteById(Long id){
        repository.delete(id);
    }

    //search
    public List<Product>findByName(String name){
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    //get all summaries
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();

        for (Product product : repository.findAll()) {
            String summary = product.getSummary();
            summaries.add(summary);
        }

        return summaries;
    }

}
