fun main() {

    // Define a reference variable 'convert1' to store a UnitConverter object or null
    var converter1: UnitConverter?
    // Define a reference variable 'convert2' to store a UnitConverter object or null
    var converter2: UnitConverter?

    // -----Metres to Feet Converter------
    // Ask the factory to create the converter object
    converter1 = ConverterFactory.getConverter("metres-feet")

    converter1?.let {    // Use the converter if it exists
        val metres = 10.0
        println("$metres metres = ${it.convert(metres)} feet")
    }

    // ----Celsius to Fahrenheit Converter------
    // Ask the factory to create another converter object
    converter2 =         ConverterFactory.getConverter("celsius-fahrenheit")

    converter2?.let {    // Use the converter if it exists
        val celsius = 25.0
        println("$celsius Celsius = ${it.convert(celsius)} Fahrenheit")
    }
}
