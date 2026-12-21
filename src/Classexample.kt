open class Persons
{
    fun add(){
        println("this is a person class.")
    }
}
class student : Persons(){
    fun show(){
        super.add()
        println("this is a student class.")
    }
}
fun main(){
    val classobj = student()
    classobj.show()
}