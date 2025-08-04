package com.example.lab9.Controller;

import com.example.lab9.Api.ApiResponse;
import com.example.lab9.Model.JobPost;
import com.example.lab9.Model.User;
import com.example.lab9.Service.JobPostService;
import com.example.lab9.Service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job-post")
@AllArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;


    @PostMapping("/add")
    public ResponseEntity<?> addJobPost(@Valid @RequestBody JobPost post, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        jobPostService.addJobPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllPost(){
        List<JobPost> result = jobPostService.getAllPost();

        if(result.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Sorry, there is no post!"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer id){
        Boolean isDeleted = jobPostService.deleteJobPost(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateJobPost(@PathVariable Integer id,@Valid @RequestBody JobPost post, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        Boolean isUpdated = jobPostService.updateJobPost(id,post);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found!"));
    }

}
