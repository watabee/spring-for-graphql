package com.github.watabee.springforgraphql.model

data class Book(
    val id: String,
    val name: String,
    val pageCount: Int,
    val authorId: String,
) {
    companion object {
        private val books = listOf(
            Book(id = "book-1", name = "Effective Java", pageCount = 416, authorId = "author-1"),
            Book(id = "book-2", name = "Hitchhiker's Guide to the Galaxy", pageCount = 208, authorId = "author-2"),
            Book(id = "book-3", name = "Down Under", pageCount = 436, authorId = "author-3"),
        )

        fun getById(bookId: String): Book? {
            return books.find { it.id == bookId }
        }
    }
}
