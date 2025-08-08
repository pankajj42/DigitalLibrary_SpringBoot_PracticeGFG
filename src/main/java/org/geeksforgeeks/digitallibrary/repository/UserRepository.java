package org.geeksforgeeks.digitallibrary.repository;

import org.geeksforgeeks.digitallibrary.entities.output.UserOutputEntity;
import org.geeksforgeeks.digitallibrary.exceptions.ResourceNotFoundException;
import org.geeksforgeeks.digitallibrary.mappers.output.UserOutputMapper;
import org.geeksforgeeks.digitallibrary.model.UserModel;
import org.geeksforgeeks.digitallibrary.repository.jpa.UserJPARepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserRepository {

    private final UserJPARepository userJPARepository;
    private final UserOutputMapper userOutputMapper;

    @Autowired
    public UserRepository(UserJPARepository userJPARepository,
                          UserOutputMapper userOutputMapper) {
        this.userJPARepository = userJPARepository;
        this.userOutputMapper = userOutputMapper;
    }

    public UserModel save(UserModel book) {
        UserOutputEntity outputEntity = this.userOutputMapper.mapFromModel(book);
        UserOutputEntity savedOutputEntity = this.userJPARepository.save(outputEntity);
        return this.userOutputMapper.mapToModel(savedOutputEntity);
    }

    public UserModel findById(long id) {
        Optional<UserOutputEntity> optionalUserOutputEntity = this.userJPARepository.findById(id);
        return optionalUserOutputEntity
                .map(this.userOutputMapper::mapToModel)
                .orElseThrow(()->new ResourceNotFoundException(UserModel.class,"ID",""+id));
    }

    public List<UserModel> findAll() {
        return this.userJPARepository
                .findAll()
                .stream()
                .map(this.userOutputMapper::mapToModel)
                .toList();
    }

    public void deleteById(long id) {
        this.userJPARepository.deleteById(id);
    }
}
