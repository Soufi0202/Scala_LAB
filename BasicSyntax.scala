object BasicSyntax {
  def main(args: Array[String]): Unit = {
    // Test 1: Tuple destructuring with types
    println("=== Test 1: Tuple with types ===")
    val (x: Int, y: String) = (7, "Ayushi")
    println(s"x = $x, y = $y")
    
    // Test 2: Tuple destructuring with type inference
    println("\n=== Test 2: Tuple with inference ===")
    val (a, b) = (7, "Ayushi")
    println(s"a = $a, b = $b")
    
    // Test 3: Sum using for loop
    println("\n=== Test 3: Sum 1-100 ===")
    var total = 0
    for (element <- (1 to 100))
      total += element
    println(s"Total: $total")
    
    // Test 4: Sum of even numbers
    println("\n=== Test 4: Sum of even numbers 1-100 ===")
    var totalEven = 0
    for (element <- (1 to 100))
      if(element % 2 == 0)
        totalEven += element
    println(s"Total Even: $totalEven")
    
    // Test 6: While loop - sum even and odd separately
    println("\n=== Test 5: While loop - Even and Odd sums ===")
    var lb = 1
    val ub = 100
    var totalEvenWhile = 0
    var totalOdd = 0
    while(lb <= ub) {
      if(lb % 2 == 0)
        totalEvenWhile += lb
      else
        totalOdd += lb
      lb += 1
    }
    println(s"Total Even: $totalEvenWhile")
    println(s"Total Odd: $totalOdd")
  }
}