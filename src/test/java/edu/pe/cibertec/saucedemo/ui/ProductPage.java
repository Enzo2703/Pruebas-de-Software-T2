package edu.pe.cibertec.saucedemo.ui;

public class ProductPage {

    public static final String SORT_DROPDOWN = "[data-test='product-sort-container']";

    public static final String FIRST_ITEM_PRICE =
            "[data-test='inventory-item']:first-child [data-test='inventory-item-price']";

    public static final String LAST_ITEM_PRICE =
            "[data-test='inventory-item']:last-child [data-test='inventory-item-price']";

    public static final String PRODUCT_NAMES = ".inventory_item_name";

    public static String productName(String productName) {
        return "text=" + productName;
    }
}
