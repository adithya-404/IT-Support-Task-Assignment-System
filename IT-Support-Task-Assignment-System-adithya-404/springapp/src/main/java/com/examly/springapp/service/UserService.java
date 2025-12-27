package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.User;

public interface UserService {
    User addUser(User user);

    List<User> getAllUsers();

    User getUserById(int id);

    User updateUser(int id, User user);
    
    Page<User> getUsersWithPagination(Pageable pageable);
    
    List<User> getUsersByRole(String role);
}
