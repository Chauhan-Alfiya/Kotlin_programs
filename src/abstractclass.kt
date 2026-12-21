abstract class demo{
    abstract fun display()
    fun show(){
        println("this is abstract class.")
    }
}
class demo1 : demo(){
    override fun display(){
        println("this is display.")
    }
}

fun main(){
    val obj = demo1()
    obj.display()
    obj.show()
}