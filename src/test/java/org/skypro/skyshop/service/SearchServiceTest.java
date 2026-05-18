package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void searchShouldReturnEmptyListWhenStorageIsEmpty() {
        when(storageService.getAllSearchables()).thenReturn(List.of());

        Collection<SearchResult> result = searchService.search("молоко");

        assertTrue(result.isEmpty());
    }

    @Test
    void searchShouldReturnEmptyListWhenNoSuitableObjects() {
        Searchable product = new SimpleProduct(
                UUID.randomUUID(),
                "Хлеб",
                100
        );

        when(storageService.getAllSearchables())
                .thenReturn(List.of(product));

        Collection<SearchResult> result = searchService.search("молоко");

        assertTrue(result.isEmpty());
    }

    @Test
    void searchShouldReturnSuitableObject() {
        Searchable product = new SimpleProduct(
                UUID.randomUUID(),
                "Молоко",
                100
        );

        Searchable article = new Article(
                UUID.randomUUID(),
                "Про шоколад",
                "Описание"
        );

        when(storageService.getAllSearchables())
                .thenReturn(List.of(product, article));

        Collection<SearchResult> result = searchService.search("моло");

        assertEquals(1, result.size());
    }

    @Test
    void searchShouldReturnEmptyListWhenPatternIsBlank() {
        Collection<SearchResult> result = searchService.search(" ");

        assertTrue(result.isEmpty());
    }
}