class UnitConvertor {

    // Fahrenheit to Celsius
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        double fahrenheit2celsius = (fahrenheit - 32) * 5 / 9;
        return fahrenheit2celsius;
    }

    // Celsius to Fahrenheit
    public static double convertCelsiusToFahrenheit(double celsius) {
        double celsius2fahrenheit = (celsius * 9 / 5) + 32;
        return celsius2fahrenheit;
    }

    // Pounds to Kilograms
    public static double convertPoundsToKilograms(double pounds) {
        double pounds2kilograms = pounds * 0.453592;
        return pounds2kilograms;
    }

    // Kilograms to Pounds
    public static double convertKilogramsToPounds(double kilograms) {
        double kilograms2pounds = kilograms * 2.20462;
        return kilograms2pounds;
    }

    // Gallons to Liters
    public static double convertGallonsToLiters(double gallons) {
        double gallons2liters = gallons * 3.78541;
        return gallons2liters;
    }

    // Liters to Gallons
    public static double convertLitersToGallons(double liters) {
        double liters2gallons = liters * 0.264172;
        return liters2gallons;
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {

        System.out.println("Fahrenheit to Celsius: " + UnitConvertor.convertFahrenheitToCelsius(100));
        System.out.println("Celsius to Fahrenheit: " + UnitConvertor.convertCelsiusToFahrenheit(37));

        System.out.println("Pounds to Kilograms: " + UnitConvertor.convertPoundsToKilograms(10));
        System.out.println("Kilograms to Pounds: " + UnitConvertor.convertKilogramsToPounds(5));

        System.out.println("Gallons to Liters: " + UnitConvertor.convertGallonsToLiters(2));
        System.out.println("Liters to Gallons: " + UnitConvertor.convertLitersToGallons(10));
    }
}