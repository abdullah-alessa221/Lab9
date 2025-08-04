package com.example.lab9.Service;

import com.example.lab9.Model.JobApplication;
import com.example.lab9.Model.JobPost;
import com.example.lab9.Model.User;
import com.example.lab9.Repository.JobApplicationRepository;
import com.example.lab9.Repository.JobPostRepository;
import com.example.lab9.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class JobApplicationService {


    private final JobApplicationRepository jopApplicationRepository;
    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;

    public Boolean applyJobApplication(Integer jobId,Integer userId, JobApplication jobApplication){

        JobPost jobPost = jobPostRepository.getById(jobId);
        User user = userRepository.getById(userId);

        if(user == null || jobPost == null){
            return false;
        }
        jopApplicationRepository.save(jobApplication);
        return true;

    }

    public List<JobApplication> getAllJobApplications(){
        return jopApplicationRepository.findAll();
    }

    public Boolean withdrawJobApplication(Integer id){
        JobApplication oldApplication = jopApplicationRepository.getById(id);

        if(oldApplication == null){
            return false;
        }
        jopApplicationRepository.delete(oldApplication);
        return true;
    }

    public Boolean updateJobApplication(Integer id, JobApplication jobApplication){
        JobApplication oldApplication = jopApplicationRepository.getById(id);

        if(oldApplication == null){
            return false;
        }
        oldApplication.setUser_id(jobApplication.getUser_id());
        oldApplication.setJob_post_id(jobApplication.getJob_post_id());
        jopApplicationRepository.save(oldApplication);

        return true;

    }
}
