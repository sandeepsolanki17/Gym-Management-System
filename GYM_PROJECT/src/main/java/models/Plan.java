package models;

public class Plan {
    private int planId;
    private String name;
    private int durationMonths;
    private double price;
    private String description;

    public Plan(int planId, String name, int durationMonths, double price, String description) {
        this.planId = planId;
        this.name = name;
        this.durationMonths = durationMonths;
        this.price = price;
        this.description = description;
    }

    public int getPlanId()           { return planId; }
    public String getName()          { return name; }
    public int getDurationMonths()   { return durationMonths; }
    public double getPrice()         { return price; }
    public String getDescription()   { return description; }

    public void setPlanId(int planId)                { this.planId = planId; }
    public void setName(String name)                 { this.name = name; }
    public void setDurationMonths(int durationMonths){ this.durationMonths = durationMonths; }
    public void setPrice(double price)               { this.price = price; }
    public void setDescription(String description)   { this.description = description; }

    @Override
    public String toString() {
        return name + "  —  " + durationMonths + " month/s  —  Rs." + String.format("%.0f", price);
    }
}
