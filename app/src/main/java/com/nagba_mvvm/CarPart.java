package com.nagba_mvvm;

public class CarPart {
    private String model, brand, price;
    private int img;

    public CarPart(String model, String brand, String price, int img) {
        this.model = model;
        this.brand = brand;
        this.price = price;
        this.img = img;
    }

    public String getModel() { return model; }
    public String getPrice() { return price; }
    public int getImg() { return img; }
}