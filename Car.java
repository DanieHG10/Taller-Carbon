public class Car implements CarbonFootprint {
    private String model;
    private double yearlyKilometers;
    private double kmPerGallon;

    public Car(String model, double yearlyKilometers, double kmPerGallon) {
        this.model = model;
        this.yearlyKilometers = yearlyKilometers;
        this.kmPerGallon = kmPerGallon;
    }

    @Override
    public double getCarbonFootprint() {
        // 1 galón de gasolina emite aprox 8.89 kg de CO2
        return (yearlyKilometers / kmPerGallon) * 8.89;
    }

    @Override
    public String getIdentifyingInfo() {
        return "Carro [Modelo: " + model + ", Recorrido anual: " + yearlyKilometers + " km]";
    }
}