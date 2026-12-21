open class polymain{
    open fun add(a:Int, b:Int){
        println(a+b)
    }
}
class poly1 :polymain(){
    override fun add(a:Int, b:Int){
        println(50+b)
    }
}
fun main(){
    val p = poly1()
    p.add(10,20)
}