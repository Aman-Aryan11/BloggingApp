package com.example.BloggingApp.repo;

import com.example.BloggingApp.model.Posts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Posts, Integer> {
}
