package com.mycompany.bozhko8;

public class Product {
    private String name;
    private String category;
    private int price;
    private String emoji;  // используем эмодзи вместо картинок (не нужно создавать PNG)

    public Product(String name, String category, int price, String emoji) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.emoji = emoji;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getPrice() { return price; }
    public String getEmoji() { return emoji; }
}