package org.example.usermanagementsoftwareexercise32.Service;

import lombok.RequiredArgsConstructor;
import org.example.usermanagementsoftwareexercise32.Api.ApiException;
import org.example.usermanagementsoftwareexercise32.Model.User;
import org.example.usermanagementsoftwareexercise32.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){

        userRepository.save(user);
    }

    public void updateUser(Integer id,User user){
        User oldUser = userRepository.findUserById(id);

        if(oldUser == null)
            throw new ApiException("User Not Found");


        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());
        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());
        oldUser.setPassword(user.getPassword());
        userRepository.save(oldUser);
    }


    public void deleteUser(Integer id){
        User user = userRepository.findUserById(id);
        if(user == null)
            throw new ApiException("User Not Found");

        userRepository.delete(user);
    }


    public String login(String username, String rawPassword){
        User user = userRepository.findUserByUsername(username);
        if (user == null) return "Incorrect Username or password";

        return user.getPassword().equals(rawPassword) ? "Logged In Successfully" : "Incorrect Username or password";
    }

    public User getUserByEmail(String email){
        User user = userRepository.findUserByEmail(email);
        if(user == null)
            throw new ApiException("User Not Found");
        return user;
    }


    public List<User> getUsersByRole(String role) {
        List<User> users = userRepository.findUsersByRole(role);
        if(users == null)
            throw new ApiException("Users Not found");

        return users;
    }

    public List<User> getUsersByAge(Integer limit){
        List<User> users = userRepository.findUsersByAge(limit);
        if(users== null)
            throw new ApiException("Users Not Found With Given Range");

        return users;
    }
}
