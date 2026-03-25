package com.example.bookfinder

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun bookData_isCorrect() {
        val book = Book("Harry Potter", "J.K Rowling", "image_url")

        assertEquals("Harry Potter", book.title)
        assertEquals("J.K Rowling", book.author)
        assertEquals("image_url", book.imageUrl)
    }

    @Test
    fun book_emptyValues() {
        val book = Book("", "", "")

        assertEquals("", book.title)
        assertEquals("", book.author)
        assertEquals("", book.imageUrl)
    }

    @Test
    fun searchQuery_notEmpty() {
        val query = "Harry Potter"

        assertTrue(query.isNotEmpty())
    }
}