package com.milosh.books.service;

import com.milosh.books.dto.BookDTO;
import com.milosh.books.entity.Book;
import com.milosh.books.exception.NoSuchBookExistsException;
import com.milosh.books.mapper.BookMapper;
import com.milosh.books.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // private helper
    private Book getBookEntity(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new NoSuchBookExistsException("Book not found with ID " + id));
    }

    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookMapper::toDTO)
                .toList();
    }

    public BookDTO getBookById(Long id) {
        Book book = getBookEntity(id);
        return BookMapper.toDTO(book);
    }

    public List<BookDTO> getAvailableBooks() {
        return bookRepository.findByAvailable(true)
                .stream()
                .map(BookMapper::toDTO)
                .toList();
    }

    public BookDTO addNewBook(BookDTO dto) {
        Book saved = bookRepository.save(BookMapper.toEntity(dto));
        return BookMapper.toDTO(saved);
    }

    public BookDTO updateBook(Long id, BookDTO dto) {

        Book book = getBookEntity(id);

        book.setBookName(dto.getBookName());
        book.setBookAuthor(dto.getBookAuthor());
        book.setAvailable(dto.isAvailable());

        return BookMapper.toDTO(bookRepository.save(book));
    }

    public void deleteBookById(Long id) {
        Book book = getBookEntity(id);
        bookRepository.delete(book);
    }
}
