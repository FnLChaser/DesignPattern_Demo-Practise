package org.xlys.tech.design.creationalPattern.factoryPattern.factory;

import org.xlys.tech.design.creationalPattern.factoryPattern.enums.ComputerType;
import org.xlys.tech.design.creationalPattern.factoryPattern.entity.Computer;
import org.xlys.tech.design.creationalPattern.factoryPattern.entity.PC;
import org.xlys.tech.design.creationalPattern.factoryPattern.entity.Server;


/**
 * 工厂设计模式的优点
 *      面向接口编程，体现了面向对象的思想；
 *      将创建对象的工作转移到了工厂类；
 *
 * */
public class ComputerFactory {


    public static Computer getComputerInstance(ComputerType type, String ram, String cpu, String disk) {
        Computer computer = null;
        switch (type) {
            case ComputerType.PC -> computer = new PC(ram, cpu, disk);
            case ComputerType.Server -> computer = new Server(ram, cpu, disk);
            default -> throw new RuntimeException("Unknown computer type");
        }
        return computer;
    }
}
