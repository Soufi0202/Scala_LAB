import scala.io.Source

object Exercise3 {
  def main(args: Array[String]) {
    println("=== Exercise 3: MapReduce Pattern ===\n")
    
    // Step 1: Create a list from 1 to 100
    println("Step 1: Create list from 1 to 100")
    val l = (1 to 100).toList
    println(s"List created with ${l.length} elements")
    
    // Step 2: Filter even numbers
    println("\nStep 2: Filter even numbers")
    val f = l.filter(ele => ele % 2 == 0)
    println(s"Filtered list has ${f.length} even numbers")
    println(s"First 5 even numbers: ${f.take(5)}")
    
    // Step 3: Map to squares
    println("\nStep 3: Map each even number to its square")
    val m = f.map(rec => rec * rec)
    println(s"First 5 squares: ${m.take(5)}")
    
    // Step 4: Reduce to sum
    println("\nStep 4: Reduce to sum all squares")
    val r = m.reduce((total, element) => total + element)
    println(s"Sum of squares of even numbers (1-100): $r")
    
    // Alternative methods
    println("\nAlternative: Using for loop")
    var total = 0
    for(e <- m) total += e
    println(s"Sum using for loop: $total")
    
    println("\nAlternative: Using sum method")
    val sumResult = m.sum
    println(s"Sum using .sum: $sumResult")
    
    // All in one line
    println("\n=== All operations in one chain ===")
    val result = (1 to 100).toList.filter(_ % 2 == 0).map(x => x * x).reduce(_ + _)
    println(s"Result: $result")
    
    // Now work with real data
    println("\n\n=== Working with Real Data (part-00000) ===")
    
    val orderItems = Source.fromFile("part-00000").getLines.toList
    println(s"Total order items: ${orderItems.length}")
    println(s"Sample record: ${orderItems(0)}")
    
    // Filter orders for product ID 2
    println("\nFilter for product ID = 2")
    val orderItemsFilter = orderItems.filter(orderItem => orderItem.split(",")(1).toInt == 2)
    println(s"Orders with product ID 2: ${orderItemsFilter.length}")
    
    // Map to extract prices (5th column, index 4)
    println("\nExtract prices (5th column)")
    val orderItemsMap = orderItemsFilter.map(orderItem => orderItem.split(",")(4).toFloat)
    println(s"First 5 prices: ${orderItemsMap.take(5)}")
    
    // Reduce to calculate total revenue
    println("\nCalculate total revenue for product ID 2")
    val orderItemsReduce = orderItemsMap.reduce((total, price) => total + price)
    println(s"Total revenue for product ID 2: $$${orderItemsReduce}")
    
    // Try with different product IDs
    println("\n=== Revenue for different products ===")
    for (productId <- List(1, 2, 3, 4, 5)) {
      val revenue = orderItems
        .filter(oi => oi.split(",")(1).toInt == productId)
        .map(oi => oi.split(",")(4).toFloat)
        .sum
      println(s"Product $productId: $$${revenue}")
    }
  }
}
