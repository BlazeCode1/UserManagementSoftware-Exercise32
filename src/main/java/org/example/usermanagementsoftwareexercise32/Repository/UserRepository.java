package org.example.usermanagementsoftwareexercise32.Repository;

import org.example.usermanagementsoftwareexercise32.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Integer> {

    @Query("select u from User u where u.id=?1 ")
    User findUserById(Integer id);
    @Query("select u from User u where u.username=?1")
    User findUserByUsername(String username);

    @Query("select u from User u where u.email=:email")
    User findUserByEmail(String email);

    @Query("select u from User u where u.role=?1")
    List<User> findUsersByRole(String role);


    @Query("select u from User u where u.age >= :limit")
    List<User> findUsersByAge(Integer limit);

}
