package org.xlys.tech.design.creationalPattern.factoryPattern;

import org.xlys.tech.design.creationalPattern.factoryPattern.entity.AccessibleProductFactory;
import org.xlys.tech.design.creationalPattern.factoryPattern.entity.Computer;
import org.xlys.tech.design.creationalPattern.factoryPattern.entity.Product;
import org.xlys.tech.design.creationalPattern.factoryPattern.enums.ComputerType;
import org.xlys.tech.design.creationalPattern.factoryPattern.factory.ComputerFactory;

public class FactoryPatternDemo {


    public static void main(String[] args) {

        // case 1: basic factory usage
        Computer pc = ComputerFactory.getComputerInstance(ComputerType.PC, "4 GB", "4 Cores", "2048 GB");
        Computer server = ComputerFactory.getComputerInstance(ComputerType.PC, "24 GB", "16 Cores", "2048*4 GB");
        System.out.println("pc = " + pc);
        System.out.println("server = " + server);

        // case 2: instance by factory while constructor cannot be accessed from other class
//        new Product("burger"); // compile error

        Product product = AccessibleProductFactory.produce("Burger");
        System.out.println("product = " + product);
    }
}
