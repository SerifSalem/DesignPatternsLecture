// Factory object responsible for creating UnitConverter instances.
// The client does not know or care which concrete class is created.
object ConverterFactory {

    fun getConverter(conversion: String): UnitConverter? {
        return when (conversion.lowercase()) {

            // Returns an object implementing UnitConverter
            "metres-feet" -> MetresToFeetConverter()
            "celsius-fahrenheit" -> CelsiusToFahrenheitConverter()

            // Unsupported conversion
            else -> null
        }
    }
}
