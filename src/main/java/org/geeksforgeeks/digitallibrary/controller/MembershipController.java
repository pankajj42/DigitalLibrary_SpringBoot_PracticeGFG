package org.geeksforgeeks.digitallibrary.controller;

import jakarta.validation.Valid;
import org.geeksforgeeks.digitallibrary.adapter.MembershipAdapter;
import org.geeksforgeeks.digitallibrary.entities.input.MembershipInputEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/membership")
public class MembershipController {

    private final MembershipAdapter membershipAdapter;

    @Autowired
    public MembershipController(MembershipAdapter membershipAdapter) {
        this.membershipAdapter = membershipAdapter;
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody
                                     MembershipInputEntity membershipInputEntity) {
        return new ResponseEntity<>(
                this.membershipAdapter.save(membershipInputEntity),
                HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> get(@PathVariable long id) {
        return new ResponseEntity<>(
                this.membershipAdapter.getById(id),
                HttpStatus.FOUND);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAllForUserId(@PathVariable long userId) {
        return new ResponseEntity<>(
                this.membershipAdapter.getAllByUserId(userId),
                HttpStatus.FOUND );
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(
                this.membershipAdapter.getAll(),
                HttpStatus.FOUND );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@Valid @RequestBody
                                        MembershipInputEntity newMembershipInputEntity,
                                    @PathVariable long id) {
        return new ResponseEntity<>(
                this.membershipAdapter.updateById(id,newMembershipInputEntity),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        return new ResponseEntity<>(
                this.membershipAdapter.deleteById(id),
                HttpStatus.OK);
    }

}
