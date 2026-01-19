package workshop11;


/**
 * Write a description of class Wheat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Wheat.java
public class Wheat extends Crop implements Transportable {

    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 80;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 1200;
    }

    @Override
    public double calculateTransportCost() {
        return 450;
    }

    @Override
    public String getTransportMethod() {
        return "Mini truck";
    }
}
