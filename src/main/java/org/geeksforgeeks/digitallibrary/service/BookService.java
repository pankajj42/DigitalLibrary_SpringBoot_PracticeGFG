package org.geeksforgeeks.digitallibrary.service;

import org.geeksforgeeks.digitallibrary.commons.Pick;
import org.geeksforgeeks.digitallibrary.model.BookModel;
import org.geeksforgeeks.digitallibrary.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookModel add(BookModel book) {
        return this.bookRepository.save(book);
    }

    public BookModel getById(long id) {
        return this.bookRepository.findById(id);
    }

    public List<BookModel> getAll() { return this.bookRepository.findAll(); }

    public BookModel updateById(long id, BookModel newBook ) {
        BookModel book = this.bookRepository.findById(id);
        book.setName(Pick.notNull(newBook.getName(), book.getName()));
        book.setAuthor(Pick.notNull(newBook.getAuthor(), book.getAuthor()));
        book.setDescription(Pick.notNull(newBook.getDescription(),book.getDescription()));
        book.setPublishedDate(Pick.notNull(newBook.getPublishedDate(), book.getPublishedDate()));

        book.setUpdatedAt(Instant.now());
        return book;
    }

    public BookModel deleteById(long id) {
        BookModel book = this.bookRepository.findById(id);
        this.bookRepository.deleteById(id);
        return book;
    }
}
