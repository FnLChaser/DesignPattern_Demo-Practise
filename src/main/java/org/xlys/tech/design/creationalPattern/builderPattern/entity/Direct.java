package org.xlys.tech.design.creationalPattern.builderPattern.entity;

/**
 * guide the process details of buildings, very flexible and resilient
 *
 * */
public class Direct {

    public static House constructBasicHouse() {
        return new House.NormalHouseBuilder()
                .buildFoundation()
                .buildRoof()
                .buildWall()
                .build();
    }

    public static House constructBasicHouseWithoutWall() {
        return new House.NormalHouseBuilder()
                .buildFoundation()
                .buildRoof()
                .build();
    }

    public static House constructVilla() {
        return new House.VillaBuilder()
                .buildFoundation()
                .buildRoof()
                .buildWall()
                .buildGarage()
                .buildPool()
                .build();
    }

    public static House constructVillaWithoutPool() {
        return new House.VillaBuilder()
                .buildFoundation()
                .buildRoof()
                .buildWall()
                .buildGarage()
                .build();
    }

}
