// UnitConverter defines the contract that all converters must follow.
// The client code depends only on this interface.
interface UnitConverter {
    fun convert(input: Double): Double
    fun reverseConvert(input: Double): Double
}
