package com.shear.classifier;

public class MethodSummary {

    private MethodType type;

    public MethodSummary(MethodType type) {
        this.type = type;
    }

    public MethodType getType() {
        return type;
    }

    public void setType(MethodType type) {
        this.type = type;
    }
}