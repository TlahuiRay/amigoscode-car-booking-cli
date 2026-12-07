package com.tlahui.user;

import java.util.List;
import java.util.UUID;

public class UserService {
    private IUserDAO userDAO;

    public UserService(IUserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public List<User> getAllUsers(){
        return userDAO.getUsers();
    }

    public User getUserByID(UUID id){
        return userDAO.getUsers()
                .stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
