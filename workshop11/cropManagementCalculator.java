package workshop11;


/**
 * Write a description of class CropManagementCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Main.java
public class cropManagementCalculator{


    public static void main(String[] args) {

        Crop rice = new Rice(1.5);
        Crop wheat = new Wheat(1.0);
        Crop maize = new Maize(0.8);

        rice.displayCropInfo();
        System.out.println();

        wheat.displayCropInfo();
        System.out.println();

        maize.displayCropInfo();
    }
}


