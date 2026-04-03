class StringWorker(
    private val stringArrayList: ArrayList<String>,
) : Worker<String>() {
    private var count = 0
    override fun toRun(start: Int, end: Int) {
        for(count in start..end){
            this.count += this.stringArrayList[count].trim().split("\\s+").size
        }
    }

}