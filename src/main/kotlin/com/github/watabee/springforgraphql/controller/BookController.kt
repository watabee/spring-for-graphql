package com.github.watabee.springforgraphql.controller

import com.github.watabee.springforgraphql.model.Author
import com.github.watabee.springforgraphql.model.Book
import org.springframework.graphql.data.method.annotation.Argument
import org.springframework.graphql.data.method.annotation.QueryMapping
import org.springframework.graphql.data.method.annotation.SchemaMapping
import org.springframework.stereotype.Controller

@Controller
class BookController {

    @QueryMapping
    fun bookById(@Argument id: String): Book? {
        return Book.getById(bookId = id)
    }

    @SchemaMapping
    fun author(book: Book): Author? {
        return Author.getById(authorId = book.authorId)
    }
}
