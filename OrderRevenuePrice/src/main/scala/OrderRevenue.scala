import scala.io.Source

object OrderRevenue {
  def main(args: Array[String]) = {
    if (args.length == 0) {
      println("Please provide an order ID as argument")
      println("Usage: scala OrderRevenue <orderId>")
      System.exit(1)
    }
    
    val orderId = args(0).toInt
    val orderItems = Source.fromFile("part-00000").getLines
    
    val orderRevenue = orderItems
      .filter(oi => oi.split(",")(1).toInt == orderId)
      .map(oi => oi.split(",")(4).toFloat)
      .reduce((t, v) => t + v)
    
    println(s"Total revenue for order $orderId: $$${orderRevenue}")
  }
}