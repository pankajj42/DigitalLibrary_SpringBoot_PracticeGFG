package org.geeksforgeeks.digitallibrary.adapter;

import org.geeksforgeeks.digitallibrary.entities.input.BookInputEntity;
import org.geeksforgeeks.digitallibrary.mappers.input.BookInputMapper;
import org.geeksforgeeks.digitallibrary.model.BookModel;
import org.geeksforgeeks.digitallibrary.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookAdapter {

    private final BookInputMapper bookInputMapper;
    private final BookService bookService;

    @Autowired
    public BookAdapter(BookInputMapper bookInputMapper,
                       BookService bookService ) {
        this.bookInputMapper = bookInputMapper;
        this.bookService = bookService;
    }

    public BookModel save(BookInputEntity inputEntity) {
        return this.bookService.add(
                this.bookInputMapper.mapToModel(inputEntity)
        );
    }

    public BookModel getById(long id ) {
        return this.bookService.getById(id);
    }

    public List<BookModel> getAll() {
        return this.bookService.getAll();
    }

    public BookModel deleteById(long id ) {
        return this.bookService.deleteById(id);
    }

    public BookModel updateById(long id, BookInputEntity newBook ) {
        return this.bookService.updateById(id,
                this.bookInputMapper.mapToModel(newBook));
    }
}
