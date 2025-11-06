object Exercise1 {
  def main(args: Array[String]) {
    println("=== Part A: Basic sum functions ===")
    println(s"Sum of numbers 1-10: ${sum(1, 10)}")
    println(s"Sum of squares 1-10: ${sumSquares(1, 10)}")
    println(s"Sum of cubes 1-10: ${sumCubes(1, 10)}")
    println(s"Sum of doubles 1-10: ${sumDoubles(1, 10)}")
    
    println("\n=== Part B: Using higher-order function ===")
    println(s"Sum of numbers 1-10: ${sum2(id, 1, 10)}")
    println(s"Sum of squares 1-10: ${sum2(square, 1, 10)}")
    println(s"Sum of cubes 1-10: ${sum2(cube, 1, 10)}")
    println(s"Sum of doubles 1-10: ${sum2(double, 1, 10)}")
  }
  
  // Part A: Individual functions
  def sum(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element
    }
    total
  }
  
  def sumSquares(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element
    }
    total
  }
  
  def sumCubes(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element * element
    }
    total
  }
  
  def sumDoubles(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * 2
    }
    total
  }
  
  // Part B: Higher-order function approach
  def sum2(func: Int => Int, lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += func(element)
    }
    total
  }
  
  // Helper functions
  def id(i: Int) = i
  def square(i: Int) = i * i
  def cube(i: Int) = i * i * i
  def double(i: Int) = i * 2
}

