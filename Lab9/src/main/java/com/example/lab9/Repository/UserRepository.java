package com.example.lab9.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.lab9.Model.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
}
