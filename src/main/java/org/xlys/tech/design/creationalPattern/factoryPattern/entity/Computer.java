package org.xlys.tech.design.creationalPattern.factoryPattern.entity;

public class Computer {


    private String RAM;
    private String CPU;
    private String DISK;
    public Computer(String RAM, String CPU, String DISK) {
        this.RAM = RAM;
        this.CPU = CPU;
        this.DISK = DISK;
    }

    public String getRAM() {
        return RAM;
    }
    public void setRAM(String RAM) {
        this.RAM = RAM;
    }

    public String getCPU() {
        return CPU;
    }
    public void setCPU(String CPU) {
        this.CPU = CPU;
    }
    public String getDISK() {
        return DISK;
    }
    public void setDISK(String DISK) {
        this.DISK = DISK;
    }

    @Override
    public String toString() {
        return "RAM=" + RAM + ", CPU=" + CPU + ", DISK=" + DISK;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
