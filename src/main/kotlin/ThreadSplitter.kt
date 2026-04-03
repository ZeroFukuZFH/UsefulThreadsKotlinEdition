class ThreadSplitter<T>(
    private val threadCount : Int
){
    private var threads = Array(threadCount){ Thread() }
    fun start(worker: Worker<T>, length: Int){
        val partition = length / this.threadCount
        val remainder = length % this.threadCount
        val start = 0
        var runnable = Array(this.threadCount) {
            Runnable {
                println("Empty Threads")
            }
        }

        for (count in 0..this.threadCount){
            val end = start + partition + (if (count < remainder) 1 else 0)
            worker.setPartitions(start,end)
            runnable[count] = worker
            this.threads[count] = Thread(runnable[count])
            this.threads[count].start()
        }
        for (count in 0..this.threadCount){
            try {
                this.threads[count].join()
            } catch (e : InterruptedException){
                println(e.message)
            }
        }
    }


}