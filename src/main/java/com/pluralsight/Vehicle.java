package com.pluralsight;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    //used in getValue() method
    private Asset a;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public double getValue(){
        double asset_value = a.getOriginalCost();

        double rate = 0.03;
        if(this.year>0 && this.year <=3){
           asset_value = asset_value * (1 - rate * this.year);
        } else if (this.year>=4 && this.year <=6) {
            asset_value = asset_value * (1 - 0.06 * this.year);
        } else if (this.year >= 7 && this.year <= 10) {
            asset_value = asset_value * (1 - 0.06 * this.year);
        } else {
            asset_value = asset_value * (1 - 1000 * this.year);
        }
        return asset_value;
    }
}
