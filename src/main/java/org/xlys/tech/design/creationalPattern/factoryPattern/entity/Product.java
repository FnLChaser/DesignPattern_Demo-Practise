package org.xlys.tech.design.creationalPattern.factoryPattern.entity;

public class Product {


    private String name;
    private int inventory;

    private Product(String name, int inventory) {
        this.name = name;
        this.inventory = inventory;
    }

    protected Product(String name) {
        this.name = name;
    }

    /**
     * method: instance by internal factory
     * */
    static class InnerProductFactory  {
        static Product produce(){
            Product burgers = new Product("Burger", 100);
            System.out.println("burgers = " + burgers);
            return burgers;
        }
    }

}
