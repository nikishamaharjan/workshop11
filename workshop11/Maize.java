package workshop11;


/**
 * Write a description of class Maize here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Maize.java
public class Maize extends Crop implements Transportable {

    public Maize(double landArea) {
        super("Maize", "Hill-friendly", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 70;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 800;
    }

    @Override
    public double calculateTransportCost() {
        return 350;
    }

    @Override
    public String getTransportMethod() {
        return "Porter / Mule (remote village)";
    }
}
