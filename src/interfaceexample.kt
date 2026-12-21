interface Idemo{
    val ch : String
    fun start()
    fun stop(){
        println("Stop interface.")
    }
}
class first :Idemo{
    override val ch : String = "this is first text"
    override fun start() {
        println("start Interface.")
    }
}

fun main(){
    val inter = first()
    inter.start()
    inter.stop()

}