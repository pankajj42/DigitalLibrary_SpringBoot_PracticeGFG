package org.geeksforgeeks.digitallibrary.controller;

import jakarta.validation.Valid;
import org.geeksforgeeks.digitallibrary.adapter.BookAdapter;
import org.geeksforgeeks.digitallibrary.entities.input.BookInputEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
public class BookController {

    private final BookAdapter bookAdapter;

    @Autowired
    public BookController(BookAdapter bookAdapter) {
        this.bookAdapter = bookAdapter;
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody BookInputEntity book) {
        return new ResponseEntity<>(
                this.bookAdapter.save(book),
                HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> get(@PathVariable long id) {
        return new ResponseEntity<>(
                this.bookAdapter.getById(id),
                HttpStatus.FOUND);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(
                this.bookAdapter.getAll(),
                HttpStatus.FOUND );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@Valid @RequestBody BookInputEntity newBook,
                                    @PathVariable long id) {
        return new ResponseEntity<>(
                this.bookAdapter.updateById(id, newBook),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        return new ResponseEntity<>(
                this.bookAdapter.deleteById(id),
                HttpStatus.OK);
    }
}
