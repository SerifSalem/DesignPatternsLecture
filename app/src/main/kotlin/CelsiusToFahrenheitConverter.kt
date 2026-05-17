// Concrete implementation of UnitConverter.
// Converts between Celsius and Fahrenheit.
class CelsiusToFahrenheitConverter : UnitConverter {
    override fun convert(input: Double): Double {
        return (input * 9 / 5) + 32    // Celsius → Fahrenheit
    }
    override fun reverseConvert(input: Double): Double {
        return (input - 32) * 5 / 9    // Fahrenheit → Celsius
    }
}
