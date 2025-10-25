package org.xlys.tech.design.creationalPattern.builderPattern.entity;

public abstract class HouseBuilder {

    House house = new House();

    abstract HouseBuilder buildFoundation();
    abstract HouseBuilder buildWall();
    abstract HouseBuilder buildRoof();

    // default implementation, optional methods
    HouseBuilder buildGarage(){
        return this;
    };
    HouseBuilder buildPool(){
        return this;
    };

    public House build(){
        return house;
    }


}
