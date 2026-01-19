package workshop11;


/**
 * Write a description of class Rice here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Rice.java
public class Rice extends Crop implements Transportable {

    public Rice(double landArea) {
        super("Rice", "Monsoon", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 100;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 2000;
    }

    @Override
    public double calculateTransportCost() {
        return 600;
    }

    @Override
    public String getTransportMethod() {
        return "Tractor on rural roads";
    }
}
