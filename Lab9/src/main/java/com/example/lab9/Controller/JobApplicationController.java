package com.example.lab9.Controller;

import com.example.lab9.Api.ApiResponse;
import com.example.lab9.Model.JobApplication;
import com.example.lab9.Repository.JobApplicationRepository;
import com.example.lab9.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job-application")
@AllArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping("/apply/{userId}/{postId}")
    public ResponseEntity<?> applyJobApplication(@PathVariable Integer userId ,@PathVariable Integer postId,@Valid @RequestBody JobApplication jobApplication, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        jobApplicationService.applyJobApplication(userId,postId,jobApplication);
        return ResponseEntity.status(200).body(new ApiResponse("Appalled successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllJobApplications(){
        List<JobApplication> result = jobApplicationService.getAllJobApplications();
        return ResponseEntity.status(200).body(result);
    }

    @DeleteMapping("/withdraw/{id}")
    public ResponseEntity<?> withdrawJobApplication(@PathVariable Integer id){
        Boolean isDeleted = jobApplicationService.withdrawJobApplication(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateJobApplication(@PathVariable Integer id,@Valid @RequestBody JobApplication jobApplication, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        Boolean isUpdated = jobApplicationService.updateJobApplication(id,jobApplication);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found!"));
    }

}
