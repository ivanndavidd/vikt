package com.gdn.vikt.model;

/**
 * @author Rendi Januar
 */
public class StopBits {
    private int id;
    private String name;

    public StopBits(int id, String name){
        super();
        this.id=id;
        this.name=name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.getName();
    }
}
