package com.example.lab9.Controller;

import com.example.lab9.Api.ApiResponse;
import com.example.lab9.Model.User;
import com.example.lab9.Service.UserService;
import jakarta.validation.Valid;
import lombok.Generated;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        List<User> result = userService.getAllUsers();

        if(result.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Sorry, there is no users!"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        Boolean isDeleted = userService.deleteUser(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("User deleted Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User Not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,@Valid @RequestBody User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        Boolean isUpdated = userService.updateUser(id,user);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User Not Found!"));
    }

}
