package org.geeksforgeeks.digitallibrary.repository;

import org.geeksforgeeks.digitallibrary.entities.output.BookOutputEntity;
import org.geeksforgeeks.digitallibrary.exceptions.ResourceNotFoundException;
import org.geeksforgeeks.digitallibrary.mappers.output.BookOutputMapper;
import org.geeksforgeeks.digitallibrary.model.BookModel;
import org.geeksforgeeks.digitallibrary.repository.jpa.BookJPARepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BookRepository {

    private final BookJPARepository bookJPARepository;
    private final BookOutputMapper bookOutputMapper;

    @Autowired
    public BookRepository(BookJPARepository bookJPARepository,
                          BookOutputMapper bookOutputMapper) {
        this.bookJPARepository = bookJPARepository;
        this.bookOutputMapper = bookOutputMapper;
    }

    public BookModel save(BookModel book) {
        BookOutputEntity outputEntity = this.bookOutputMapper.mapFromModel(book);
        BookOutputEntity savedOutputEntity = this.bookJPARepository.save(outputEntity);
        return this.bookOutputMapper.mapToModel(savedOutputEntity);
    }

    public BookModel findById(long id) {
        Optional<BookOutputEntity> optionalBookOutputEntity
                = this.bookJPARepository.findById(id);
        return optionalBookOutputEntity
                .map(this.bookOutputMapper::mapToModel)
                .orElseThrow(()->new ResourceNotFoundException(BookModel.class,"ID",""+id));
    }

    public List<BookModel> findAll() {
        return this.bookJPARepository
                .findAll()
                .stream()
                .map(this.bookOutputMapper::mapToModel)
                .toList();
    }

    public void deleteById(long id) {
        this.bookJPARepository.deleteById(id);
    }
}
