package org.xlys.tech.design.creationalPattern.factoryPattern.enums;

public enum ComputerType {

    PC("PC","Personal Conputer"),
    Server("Server","Enterprise Computer");

    public String type;
    public String description;

    ComputerType(String type, String description) {
        this.type = type;
        this.description = description;
    }

}
