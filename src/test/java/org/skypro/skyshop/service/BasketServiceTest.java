package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BasketServiceTest {

    private ProductBasket productBasket;
    private StorageService storageService;
    private BasketService basketService;

    @BeforeEach
    void setUp() {
        productBasket = mock(ProductBasket.class);
        storageService = mock(StorageService.class);

        basketService = new BasketService(productBasket, storageService);
    }

    @Test
    void addProductShouldThrowExceptionWhenProductNotExists() {
        UUID id = UUID.randomUUID();

        when(storageService.getProductById(id))
                .thenReturn(Optional.empty());

        assertThrows(NoSuchProductException.class,
                () -> basketService.addProduct(id));
    }

    @Test
    void addProductShouldCallAddProductMethod() {
        UUID id = UUID.randomUUID();

        Product product = new SimpleProduct(id, "Молоко", 100);

        when(storageService.getProductById(id))
                .thenReturn(Optional.of(product));

        basketService.addProduct(id);

        verify(productBasket).addProduct(id);
    }

    @Test
    void getUserBasketShouldReturnEmptyBasket() {
        when(productBasket.getProducts())
                .thenReturn(Map.of());

        UserBasket basket = basketService.getUserBasket();

        assertTrue(basket.getItems().isEmpty());
    }

    @Test
    void getUserBasketShouldReturnBasketWithProducts() {
        UUID id = UUID.randomUUID();

        Product product = new SimpleProduct(id, "Молоко", 100);

        Map<UUID, Integer> products = new HashMap<>();
        products.put(id, 2);

        when(productBasket.getProducts())
                .thenReturn(products);

        when(storageService.getProductById(id))
                .thenReturn(Optional.of(product));

        UserBasket basket = basketService.getUserBasket();

        assertEquals(1, basket.getItems().size());
    }
}