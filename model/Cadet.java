package com.codegnan.model;


/**
 * Model class representing Cadet table
 */
public class Cadet {

    private int cadetId;
    private int batch;
    private String name;
    private String designation;

    public Cadet(int cadetId, int batch, String name, String designation) {
        this.cadetId = cadetId;
        this.batch = batch;
        this.name = name;
        this.designation = designation;
    }

    public int getCadetId() {
        return cadetId;
    }

    public int getBatch() {
        return batch;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    @Override
    public String toString() {
        return "Cadet [cadetId=" + cadetId +
               ", batch=" + batch +
               ", name=" + name +
               ", designation=" + designation + "]";
    }
}