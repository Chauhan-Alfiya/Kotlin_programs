open class car(var name : String){
    fun start(){
        println("Name is $name")
    }
}

class bmw(var subname: String) :car(subname)
{
    fun fast() {
        println(subname)
    }
}

fun main(){
    val c = bmw("bmw")
    c.fast()
    c.start()
}
