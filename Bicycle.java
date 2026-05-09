public class Bicycle implements CarbonFootprint {
    private String brand;
    private String type;

    public Bicycle(String brand, String type) {
        this.brand = brand;
        this.type = type;
    }

    @Override
    public double getCarbonFootprint() {
        // Las bicicletas impulsadas por humanos no generan emisiones directas de CO2
        return 0.0;
    }

    @Override
    public String getIdentifyingInfo() {
        return "Bicicleta [Marca: " + brand + ", Tipo: " + type + "]";
    }
}