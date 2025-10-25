package org.xlys.tech.design.creationalPattern.builderPattern.entity;

public class Animal {
    private String name;
    private int maxLifeSpan;
    private String maxWeight;


    public static class Builder {
        private final Animal target;

        public Builder() {
            target = new Animal();
        }

        public Builder name(String name) {
            this.target.name = name;
            return this;
        }

        public Builder maxLifeSpan(int maxLifeSpan) {
            this.target.maxLifeSpan = maxLifeSpan;
            return this;
        }

        public Builder maxWeight(String maxWeight) {
            this.target.maxWeight = maxWeight;
            return this;
        }

        public Animal build() {
            Animal animal = new Animal();
            animal.name = target.name;
            animal.maxLifeSpan = target.maxLifeSpan;
            animal.maxWeight = target.maxWeight;
            return animal;
        }
    }

    @Override
    public String toString() {
        return "{" +
                "name='" + name + '\'' +
                ", maxLifeSpan=" + maxLifeSpan +
                ", maxWeight='" + maxWeight + '\'' +
                '}';
    }
}
