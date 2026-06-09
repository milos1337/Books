package com.milosh.books.mapper;

import com.milosh.books.dto.BookDTO;
import com.milosh.books.entity.Book;

public class BookMapper {

    public static BookDTO toDTO(Book book) {

        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setBookName(book.getBookName());
        dto.setBookAuthor(book.getBookAuthor());
        dto.setAvailable(book.isAvailable());

        return dto;
    }

    public static Book toEntity(BookDTO dto) {

        Book book = new Book();
        book.setId(dto.getId());
        book.setBookName(dto.getBookName());
        book.setBookAuthor(dto.getBookAuthor());
        book.setAvailable(dto.isAvailable());

        return book;
    }
}
