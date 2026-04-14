package edu.pe.cibertec.saucedemo.ui;

public class CarritoPage {

    public static final String CART_LINK = "[data-test='shopping-cart-link']";
    public static final String CART_BADGE = "[data-test='shopping-cart-badge']";
    public static final String CART_ITEMS = "[data-test='inventory-item-name']";

    public static String addToCartButton(String productName) {
        return "//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and text()='" + productName + "']]//button[starts-with(@data-test,'add-to-cart')]";
    }

    public static String removeButton(String productName) {
        return "//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and text()='" + productName + "']]//button[starts-with(@data-test,'remove')]";
    }
}
