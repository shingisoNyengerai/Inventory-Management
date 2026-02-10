package com.Cicosy.Inventory.Management.Service;
import com.Cicosy.Inventory.Management.repository.UserRepository;
import com.Cicosy.Inventory.Management.model.User;
import java.util.List;

public interface UserService {
    List<User>getAllUsers();
    void saveUser(User user);
    User getUserById(long Id);
    void deleteUserById(long Id);

}
