package practice_java;

// SmartThermostat class
class SmartThermostat {
    private double temperature;  // in Celsius
    private String mode;         // COOL, HEAT, OFF, AUTO

    // Method to set temperature and mode
    public void setTemperatureAndMode(double temperature, String mode) {
        if (mode.equalsIgnoreCase("COOL") || 
            mode.equalsIgnoreCase("HEAT") || 
            mode.equalsIgnoreCase("OFF")  || 
            mode.equalsIgnoreCase("AUTO")) {
            
            this.temperature = temperature;
            this.mode = mode.toUpperCase();
            
            System.out.println("Thermostat set to " + this.temperature + "°C in " + this.mode + " mode.");
        } else {
            System.out.println("Invalid mode! Please choose COOL, HEAT, OFF, or AUTO.");
        }
    }

    // Getter methods
    public double getTemperature() {
        return temperature;
    }

    public String getMode() {
        return mode;
    }
}

// Main class
public class mj {
    public static void main(String[] args) {
        SmartThermostat thermostat = new SmartThermostat();

        thermostat.setTemperatureAndMode(24.5, "COOL");
        thermostat.setTemperatureAndMode(20, "HEAT");
        thermostat.setTemperatureAndMode(22, "SLEEP"); // invalid mode
    }
}
