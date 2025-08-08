package org.geeksforgeeks.digitallibrary.controller;

import jakarta.validation.Valid;
import org.geeksforgeeks.digitallibrary.adapter.UserAdapter;
import org.geeksforgeeks.digitallibrary.entities.input.UserInputEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserAdapter userAdapter;

    @Autowired
    public UserController(UserAdapter userAdapter) { this.userAdapter = userAdapter; }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody UserInputEntity user) {
        return new ResponseEntity<>(
                this.userAdapter.save(user),
                HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> get(@PathVariable long id) {
        return new ResponseEntity<>(
                this.userAdapter.getById(id),
                HttpStatus.FOUND);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(
                this.userAdapter.getAll(),
                HttpStatus.FOUND );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@Valid @RequestBody UserInputEntity newUser,
                                    @PathVariable long id) {
        return new ResponseEntity<>(
                this.userAdapter.updateById(id, newUser),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        return new ResponseEntity<>(
                this.userAdapter.deleteById(id),
                HttpStatus.OK);
    }
}
