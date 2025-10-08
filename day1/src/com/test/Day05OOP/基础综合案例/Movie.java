package com.test.Day05OOP.基础综合案例;

public class Movie {
    private String name;
    private double price;
    private int id;
    /*
    实体类，需要私有属性，get set方法，以及无参构造器
     */

    public Movie(String name, double price, int id) {
        this.name = name;
        this.price = price;
        this.id = id;
    }

    public Movie() {
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }
}
