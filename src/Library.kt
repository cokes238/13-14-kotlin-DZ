class Library<T>(private val items: MutableList<T> = mutableListOf()) {

    fun addItem(item: T) {
        items.add(item)
    }

    fun getAllItems(): List<T> = items.toList()
}
