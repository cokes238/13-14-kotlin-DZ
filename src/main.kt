fun filterByYear(items: List<LibraryItem>, year: Int): List<Book> =
    items.filterIsInstance<LibraryItem.BookItem>()
        .map { it.book }
        .filter { it.year == year }

fun sortByTitle(items: List<LibraryItem>): List<LibraryItem> =
    items.sortedBy {
        when (it) {
            is LibraryItem.BookItem -> it.book.title
            is LibraryItem.MagazineItem -> it.magazine.title
            is LibraryItem.DVDItem -> it.dvd.title
        }
    }

fun groupByAuthor(items: List<LibraryItem>): Map<String, List<Book>> =
    items.filterIsInstance<LibraryItem.BookItem>()
        .map { it.book }
        .groupBy { it.author }

fun calculateTotalDuration(items: List<LibraryItem>): Int =
    items.filterIsInstance<LibraryItem.DVDItem>()
        .sumOf { it.dvd.duration }

fun main() {
    val book1 = Book("Голодные игры", "Сьюзен Коллинз", 2008, "11111")
    val book2 = Book("Метро 2033", "Дмитрий Глуховский", 2005, "22222")
    val magazine1 = Magazine("Кот Шрёдингера", 12, "Декабрь")
    val dvd1 = DVD("Человек-паук: Нет пути домой", "Джон Уоттс", 148)
    val dvd2 = DVD("Дюна: Часть вторая", "Дени Вильнёв", 166)

    val library = Library<LibraryItem>()
    library.addItem(LibraryItem.BookItem(book1))
    library.addItem(LibraryItem.BookItem(book2))
    library.addItem(LibraryItem.MagazineItem(magazine1))
    library.addItem(LibraryItem.DVDItem(dvd1))
    library.addItem(LibraryItem.DVDItem(dvd2))

    val allItems = library.getAllItems()

    println("Все элементы библиотеки:")
    allItems.forEach { println(it) }

    println("\nКниги 2008 года:")
    println(filterByYear(allItems, 2008))

    println("\nСортировка по названию:")
    sortByTitle(allItems).forEach { println(it) }

    println("\nГруппировка по авторам:")
    println(groupByAuthor(allItems))

    println("\nОбщая продолжительность всех DVD:")
    println("${calculateTotalDuration(allItems)} минут")
}