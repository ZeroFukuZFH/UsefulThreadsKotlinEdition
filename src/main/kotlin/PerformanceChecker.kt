class PerformanceChecker {
    fun start(callback : ()->Unit){
        val start = System.currentTimeMillis()
        callback()
        val end = System.currentTimeMillis()
        println("TIME : ${end - start}")
    }
}