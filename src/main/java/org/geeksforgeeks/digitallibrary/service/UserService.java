package org.geeksforgeeks.digitallibrary.service;

import org.geeksforgeeks.digitallibrary.commons.Pick;
import org.geeksforgeeks.digitallibrary.model.UserModel;
import org.geeksforgeeks.digitallibrary.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserModel add(UserModel userModel) {
        return this.userRepository.save(userModel);
    }

    public UserModel getById(long id) {
        return this.userRepository.findById(id);
    }

    public List<UserModel> getAll() { return this.userRepository.findAll(); }

    public UserModel updateById(long id, UserModel newUser ) {
        UserModel userModel = this.userRepository.findById(id);
        userModel.setFirstName(Pick.notNull(newUser.getFirstName(), userModel.getFirstName()));
        userModel.setLastName(Pick.notNull(newUser.getLastName(), userModel.getLastName()));
        userModel.setDob(Pick.notNull(newUser.getDob(),userModel.getDob()));
        userModel.setEmail(Pick.notNull(newUser.getEmail(), userModel.getEmail()));
        userModel.setPhoneNumber(Pick.notNull(newUser.getPhoneNumber(), userModel.getPhoneNumber()));
        userModel.calcAge();

        userModel.setUpdatedAt(Instant.now());
        return userModel;
    }

    public UserModel deleteById(long id) {
        UserModel user = this.userRepository.findById(id);
        this.userRepository.deleteById(id);
        return user;
    }
}
