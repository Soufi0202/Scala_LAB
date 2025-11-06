object PatternMatching {
  def main(args: Array[String]) {
    println("=== Simple Pattern Matching ===")
    println(matchTest(1))
    println(matchTest(2))
    println(matchTest(3))
    
    println("\n=== Pattern Matching with Case Classes ===")
    val alice = new Person("Alice", 25)
    val bob = new Person("Bob", 32)
    val charlie = new Person("Charlie", 32)
    
    for (person <- List(alice, bob, charlie)) {
      person match {
        case Person("Alice", 25) => println("Hi Alice!")
        case Person("Bob", 32) => println("Hi Bob!")
        case Person(name, age) => println("Age: " + age + " year, name: " + name + "?")
      }
    }
  }
  
  def matchTest(x: Int): String = x match {
    case 1 => "one"
    case 2 => "two"
    case _ => "many"
  }
  
  case class Person(name: String, age: Int)
}