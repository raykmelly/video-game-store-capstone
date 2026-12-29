package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)      // turns on the mocking tool
class ProductServiceTest
{
    @Mock
    ProductRepository productRepository;  // the fake database

    @InjectMocks
    ProductService productService;        // the real code, using the fake

    @Test                                 // "this method is a test"
    void listByCategoryId_returnsWhatTheDatabaseGives()
    {
        // Arrange: the fake holds one product in category 1
        Product game = new Product();
        when(productRepository.findByCategoryId(1)).thenReturn(List.of(game));

        // Act: run the real method
        List<Product> result = productService.listByCategoryId(1);

        // Assert: we expect 1 product back
        assertEquals(1, result.size());
    }

    @Test
    void search_withNoFilters_returnsNonFeaturedProductsToo()
    {
        // Arrange: make two products, one featured and one not.
        //          Tell the fake what findAll() should return.
        Product game1 = new Product();
        game1.setFeatured(true);
        Product game2 = new Product();
        game2.setFeatured(false);
        when(productRepository.findAll()).thenReturn(List.of(game1,game2));

        // Act: call search with four nulls.
        List<Product> result = productService.search(null,null,null,null);

        // Assert: how many products should come back?
        assertEquals(2,result.size());
    }
}
