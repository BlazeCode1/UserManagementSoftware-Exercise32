package org.example.usermanagementsoftwareexercise32.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.usermanagementsoftwareexercise32.Api.ApiResponse;
import org.example.usermanagementsoftwareexercise32.Model.User;
import org.example.usermanagementsoftwareexercise32.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.View;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final View error;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.ok(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors err){
        if(err.hasErrors()){
            HashMap<String,String> errors = new HashMap<>();
            for (FieldError e : err.getFieldErrors()){
                errors.put(e.getField(),e.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        userService.addUser(user);
        return ResponseEntity.ok(new ApiResponse("User Added Successfully"));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,@Valid @RequestBody User user,Errors err){
        if(err.hasErrors()){
            HashMap<String,String> errors = new HashMap<>();
            for (FieldError e : err.getFieldErrors()){
                errors.put(e.getField(),e.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        userService.updateUser(id,user);
        return ResponseEntity.ok(new ApiResponse("User Updated Successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.ok(new ApiResponse("User deleted Successfully"));
    }

    @PostMapping("/login/{username}/{rawPassword}")
    public ResponseEntity<?> userLogin(@PathVariable String username,@PathVariable String rawPassword){
        String result = userService.login(username,rawPassword);
        if(result.equalsIgnoreCase("Logged In Successfully")){
            return ResponseEntity.ok(new ApiResponse(result));
        }
        return ResponseEntity.badRequest().body(new ApiResponse(result));
    }



    @GetMapping("/get/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email){
        User user =userService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/get/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role){
        return ResponseEntity.ok(userService.getUsersByRole(role));
    }

    @GetMapping("/get/age/{limit}")
    public ResponseEntity<?> getUsersByAge(@PathVariable Integer limit){
        return ResponseEntity.ok(userService.getUsersByAge(limit));
    }


}
