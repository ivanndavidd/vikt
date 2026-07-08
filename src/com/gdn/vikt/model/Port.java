package com.gdn.vikt.model;

/**
 * @author Rendi Januar
 */
public class Port {
    private String id;
    private String name;
    private int type;

    public Port(String value, String name, int type){
        super();
        this.id=value;
        this.name=name;
        this.type=type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return this.getName();
    }
}
