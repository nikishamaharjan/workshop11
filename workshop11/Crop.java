package workshop11;


/**
 * Write a description of class Crop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Crop.java
public abstract class Crop {

    String cropName;
    String season;
    double landArea; 

    // Constructor
    public Crop(String cropName, String season, double landArea) {
        this.cropName = cropName;
        this.season = season;
        this.landArea = landArea;
    }

    // Abstract methods
    public abstract double calculateYield();
    public abstract double calculateWaterRequirement();

    // Concrete method
    public void displayCropInfo() {
        System.out.println("Crop Name: " + cropName);
        System.out.println("Season: " + season);
        System.out.println("Land Area: " + landArea + " acres");
        System.out.println("Estimated Yield: " + calculateYield() + " units");
        System.out.println("Water Required: " + calculateWaterRequirement() + " liters");
    }
}
