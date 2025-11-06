import java.io._

object Demo {
  def main(args: Array[String]) {
    // Example 1: Greeting with type annotation
    println("=== Example 1: Greeting ===")
    val greeting: String = "Hello, world!"
    println(greeting)
    
    // Example 2: String length
    println("\n=== Example 2: String Length ===")
    var palindrome = "Dot saw I was Tod"
    var len = palindrome.length()
    println("String Length is : " + len)
    
    // Example 3: String concatenation
    println("\n=== Example 3: String Concatenation ===")
    var str1 = "Dot saw I was "
    var str2 = "Tod"
    println("Dot " + str1 + str2)
    
    // Example 4: Printf-style formatting
    println("\n=== Example 4: Printf ===")
    var floatVar = 12.456
    var intVar = 2000
    var stringVar = "Hello, Scala!"
    printf("The value of the float variable is %f, while the value of the integer variable is %d, and the string is %s\n", floatVar, intVar, stringVar)
    
    // Example 5: String interpolation
    println("\n=== Example 5: String Interpolation ===")
    val name = "James"
    println(s"Hello, $name")
    println(s"1 + 1 = ${1 + 1}")
  }
}