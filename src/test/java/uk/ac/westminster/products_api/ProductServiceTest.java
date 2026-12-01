package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void shouldReturnAllProducts() {

        List<Product> products = List.of();

        when(repository.findAll()).thenReturn(products);

        List<Product> result = service.getAllProducts();

        assertEquals(products, result);
    }

    @Test
    void shouldReturnProductById() {

        Product product = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2);

        when(repository.findById(1L))
                .thenReturn(Optional.of(product));

        Optional<Product> result = service.getProductById(1L);

        assertTrue(result.isPresent());
        assertEquals("E-book", result.get().getName());
    }

    @Test
    void shouldReturnEmptyWhenProductNotFound() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<Product> result = service.getProductById(99L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldCallRepositoryToGetAllProducts() {

        when(repository.findAll()).thenReturn(List.of());

        service.getAllProducts();

        verify(repository).findAll();
    }

    @Test
    void shouldNotDeleteProductWhenGettingAllProducts() {

        when(repository.findAll()).thenReturn(List.of());

        service.getAllProducts();

        verify(repository, never()).delete(anyLong());
    }

}