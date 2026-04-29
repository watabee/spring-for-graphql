package com.github.watabee.springforgraphql.model

data class Author(
    val id: String,
    val firstName: String,
    val lastName: String,
) {
    companion object {
        private val authors = listOf(
            Author(id = "author-1", firstName = "Joshua", lastName = "Bloch"),
            Author(id = "author-2", firstName = "Douglas", lastName = "Adams"),
            Author(id = "author-3", firstName = "Bill", lastName = "Bryson"),
        )

        fun getById(authorId: String): Author? {
            return authors.find { it.id == authorId }
        }
    }
}
