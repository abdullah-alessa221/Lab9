package com.example.lab9.Service;

import com.example.lab9.Model.JobPost;
import com.example.lab9.Model.User;
import com.example.lab9.Repository.JobPostRepository;
import com.example.lab9.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;

    public void addJobPost(JobPost post){
        jobPostRepository.save(post);
    }

    public List<JobPost> getAllPost(){
        return jobPostRepository.findAll();
    }

    public Boolean deleteJobPost(Integer id){
        JobPost oldPost = jobPostRepository.getById(id);

        if(oldPost == null){
            return false;
        }
        jobPostRepository.delete(oldPost);
        return true;
    }

    public Boolean updateJobPost(Integer id, JobPost post){
        JobPost oldPost = jobPostRepository.getById(id);

        if(oldPost == null){
            return false;
        }

        oldPost.setTitle(post.getTitle());
        oldPost.setDescription(post.getDescription());
        oldPost.setLocation(post.getLocation());
        oldPost.setSalary(post.getSalary());
        oldPost.setPosting_date(post.getPosting_date());

        jobPostRepository.save(oldPost);

        return true;

    }
}
