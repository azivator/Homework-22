package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Optional;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new LinkedHashMap<>();
        this.articles = new LinkedHashMap<>();
        fillTestData();
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> result = new ArrayList<>();
        result.addAll(products.values());
        result.addAll(articles.values());
        return result;
    }

    private void fillTestData() {
        Product moloko = new SimpleProduct(UUID.randomUUID(), "Молоко", 100);
        Product shokolad = new FixPriceProduct(UUID.randomUUID(), "Шоколад");
        Product pelmeni = new FixPriceProduct(UUID.randomUUID(), "Пельмени");
        Product kvas = new DiscountedProduct(UUID.randomUUID(), "Квас", 80, 10);
        Product sirok = new SimpleProduct(UUID.randomUUID(), "Сырок", 15);
        Product pechenki = new DiscountedProduct(UUID.randomUUID(), "Печеньки", 20, 25);

        products.put(moloko.getId(), moloko);
        products.put(shokolad.getId(), shokolad);
        products.put(pelmeni.getId(), pelmeni);
        products.put(kvas.getId(), kvas);
        products.put(sirok.getId(), sirok);
        products.put(pechenki.getId(), pechenki);

        Article article1 = new Article(
                UUID.randomUUID(),
                "Как выбрать молоко",
                "Обращайте внимание на срок годности, состав и жирность"
        );

        Article article2 = new Article(
                UUID.randomUUID(),
                "Про шоколад",
                "Хороший шоколад содержит какао-масло, так же чем выше процент какао в шоколаде, тем он более горький"
        );

        articles.put(article1.getId(), article1);
        articles.put(article2.getId(), article2);
    }
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}