object Exercise2 {
  def main(args: Array[String]) {
    
    println("=== Testing Order WITHOUT val ===")
    println("If we define: class Order(orderId: Int, orderDate: String, ...)")
    println("The attributes are NOT accessible from outside the class")
    println("They are just constructor parameters\n")
    
    println("=== Testing Order WITH val ===")
    class OrderWithVal(val orderId: Int, val orderDate: String, 
                       val orderCustomerId: Int, val orderStatus: String) {
      println("Je suis dans le constructeur")
      override def toString = "Order(" + orderId + "," + orderDate + "," + 
                             orderCustomerId + "," + orderStatus + ")"
    }
    
    val order1 = new OrderWithVal(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println("\nAccessing attributes:")
    println(s"Order ID: ${order1.orderId}")
    println(s"Order Date: ${order1.orderDate}")
    println(s"Customer ID: ${order1.orderCustomerId}")
    println(s"Status: ${order1.orderStatus}")
    println(s"Full order: $order1")
    
    // Try to modify (will fail because val is immutable)
    println("\n=== Trying to modify val (immutable) ===")
    println("order1.orderId = 2  // This would give an error!")
    println("val makes attributes READ-ONLY")
    
    println("\n=== Testing Order WITH var (mutable) ===")
    class OrderMutable(var orderId: Int, var orderDate: String, 
                       var orderCustomerId: Int, var orderStatus: String) {
      override def toString = "Order(" + orderId + "," + orderDate + "," + 
                             orderCustomerId + "," + orderStatus + ")"
    }
    
    val order2 = new OrderMutable(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println(s"Before: $order2")
    
    // Now we can modify
    order2.orderId = 2
    order2.orderStatus = "PENDING"
    println(s"After modification: $order2")
    
    println("\n=== ANSWER to question 1 ===")
    println("To add modifiers (setters), use 'var' instead of 'val'")
    println("- val: creates getter only (read-only)")
    println("- var: creates both getter and setter (read-write)")
  }
}
