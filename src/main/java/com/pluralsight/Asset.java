package com.pluralsight;

public class Asset {
    private String description;
    private String dateAcquired;
    private double originalcost;

    // Constructor
    public Asset(String description, String dateAcquired, double originalcost) {
        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalcost = originalcost;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String getDateAcquired() {
        return dateAcquired;
    }

    public void setDateAcquired(String dateAcquired) {
        this.description = dateAcquired;
    }

    public double getOriginalcost() {
        return originalcost;
    }
    public void setOriginalcost(double originalcost) {
        this.originalcost = originalcost;
    }

    public double getValue () {
        return originalcost;
    }
}
