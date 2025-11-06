object Functions {
  def main(args: Array[String]) {
    // Example 1: Basic function
    println("=== Basic Function ===")
    println("Returned Value : " + addInt(5, 7))
    
    // Example 2: Closure
    println("\n=== Closure ===")
    println("multiplier(1) value = " + multiplier(1))
    println("multiplier(2) value = " + multiplier(2))
    
    // Change factor and see the effect
    factor = 5
    println("\nAfter changing factor to 5:")
    println("multiplier(1) value = " + multiplier(1))
    println("multiplier(2) value = " + multiplier(2))
  }
  
  def addInt(a: Int, b: Int): Int = {
    var sum: Int = 0
    sum = a + b
    return sum
  }
  
  var factor = 3
  val multiplier = (i: Int) => i * factor
}