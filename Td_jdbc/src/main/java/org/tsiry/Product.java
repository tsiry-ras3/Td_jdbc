package org.tsiry;

import java.time.Instant;

public class Product {
    private int id;
    private String name;
    private double price;
    private Instant creationDatetime;
    private Category category;

    String getCategoryName() {
        return this.category.setName();
    }
}
