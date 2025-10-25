package org.xlys.tech.design.creationalPattern.factoryPattern.entity;

/**
 * can access because Factory and target class(Product) lies in same package
 * */
public class AccessibleProductFactory {
    public static Product produce(String productName) {
        return new Product(productName);
    }
}
