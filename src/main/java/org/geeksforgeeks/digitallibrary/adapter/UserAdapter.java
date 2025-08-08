package org.geeksforgeeks.digitallibrary.adapter;

import org.geeksforgeeks.digitallibrary.entities.input.UserInputEntity;
import org.geeksforgeeks.digitallibrary.mappers.input.UserInputMapper;
import org.geeksforgeeks.digitallibrary.model.UserModel;
import org.geeksforgeeks.digitallibrary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserAdapter {

    private final UserInputMapper userInputMapper;
    private final UserService userService;

    @Autowired
    public UserAdapter(UserInputMapper userInputMapper,
                       UserService userService) {
        this.userInputMapper = userInputMapper;
        this.userService = userService;
    }

    public UserModel save(UserInputEntity userEntity) {
        return this.userService.add(
                this.userInputMapper.mapToModel(userEntity)
        );
    }

    public UserModel getById(long id ) {
        return this.userService.getById(id);
    }

    public List<UserModel> getAll() {
        return this.userService.getAll();
    }

    public UserModel deleteById(long id ) {
        return this.userService.deleteById(id);
    }

    public UserModel updateById(long id, UserInputEntity newUser ) {
        return this.userService.updateById(id,
                this.userInputMapper.mapToModel(newUser));
    }
}
