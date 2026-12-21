fun main(){

    try {
        val a: Float = 10f
        val b: Float = 0f
        val c: Float = a / b
        println(c)
    }
    catch(e: ArithmeticException){
        println(e)
    }
}