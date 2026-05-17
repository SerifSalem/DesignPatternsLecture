// Concrete implementation of UnitConverter.
// Converts between metres and feet.
class MetresToFeetConverter : UnitConverter {
    override fun convert(input: Double): Double {
        return input / 0.305    // metres → feet
    }
    override fun reverseConvert(input: Double): Double {
        return input * 0.305    // feet → metres
    }
}
