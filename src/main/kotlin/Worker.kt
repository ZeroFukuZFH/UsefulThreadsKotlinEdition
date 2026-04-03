abstract class Worker<T> : Runnable {
    protected var start : Int = -1
    protected var end : Int = -1
    fun setPartitions(start : Int, end : Int){
        this.start = start
        this.end = end
    }
    abstract fun toRun(start : Int, end : Int)
    override fun run() {
        toRun(this.start,this.end)
    }
}