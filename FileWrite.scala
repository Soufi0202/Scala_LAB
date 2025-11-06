import java.io._

object FileWrite {
  def main(args: Array[String]) {
    val writer = new PrintWriter(new File("output.txt"))
    writer.write("Hello Scala\n")
    writer.write("This is a scala lab\n")
    writer.write("Written by Soufiane")
    writer.close()
    println("File written successfully!")
  }
}