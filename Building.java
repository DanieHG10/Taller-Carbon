public class Building implements CarbonFootprint {
    private String address;
    private double monthlyKwh;
    private double monthlyGasCubicMeters;

    public Building(String address, double monthlyKwh, double monthlyGasCubicMeters) {
        this.address = address;
        this.monthlyKwh = monthlyKwh;
        this.monthlyGasCubicMeters = monthlyGasCubicMeters;
    }

    @Override
    public double getCarbonFootprint() {
        // Huella anual: (Electricidad + Gas) * 12 meses
        double electricityFootprint = monthlyKwh * 0.4; // 0.4 kg CO2 por kWh
        double gasFootprint = monthlyGasCubicMeters * 2.0; // 2.0 kg CO2 por m3
        return (electricityFootprint + gasFootprint) * 12;
    }

    @Override
    public String getIdentifyingInfo() {
        return "Edificio [Dirección: " + address + "]";
    }
}