package org.xlys.tech.design.creationalPattern.builderPattern.entity;

public class House {


    private String foundation;

    private String wall;

    private String roof;

    private String garage;

    private String pool;

    @Override
    public String toString() {
        return "{" +
                "foundation='" + foundation + '\'' +
                ", wall='" + wall + '\'' +
                ", roof='" + roof + '\'' +
                ", garage='" + garage + '\'' +
                ", pool='" + pool + '\'' +
                '}';
    }


    static class NormalHouseBuilder extends HouseBuilder{

        @Override
        HouseBuilder buildFoundation() {
            this.house.foundation = "Normal-tier foundation";
            return this;
        }

        @Override
        HouseBuilder buildWall() {
            this.house.wall = "Normal-tier wall";
            return this;
        }

        @Override
        HouseBuilder buildRoof() {
            this.house.roof = "Normal-tier roof";
            return this;
        }
    }

    static class VillaBuilder extends HouseBuilder{

        @Override
        HouseBuilder buildFoundation() {
            this.house.foundation = "Top-tier foundation";
            return this;
        }

        @Override
        HouseBuilder buildWall() {
            this.house.wall = "Top-tier wall";
            return this;
        }

        @Override
        HouseBuilder buildRoof() {
            this.house.roof = "Top-tier roof";
            return this;
        }

        @Override
        HouseBuilder buildGarage() {
            this.house.garage = "Top-tier garage, significant view";
            return this;
        }

        @Override
        HouseBuilder buildPool() {
            this.house.pool = "Very big and clean pool, convenient for kids";
            return this;
        }
    }
}
