package com.example.BloggingApp.controller;

import com.example.BloggingApp.model.Posts;
import com.example.BloggingApp.repo.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class PostController {

    @Autowired
    PostRepo repo;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("Posts", repo.findAll());
        return "index";
    }

    @GetMapping({"/new"})
    public String newPost(Model model) {
        model.addAttribute("Posts", new Posts());
        return "newPost";
    }

    @PostMapping("/save")
    public String savePost(@ModelAttribute("Posts") Posts post) {
        repo.save(post);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable int id, Model model) {
        Optional<Posts> post = repo.findById(id);

        if(post.isEmpty()) {
            return "redirect:/";
        }

        model.addAttribute("Posts", post);
        return "editPost";
    }

    @PostMapping("/update")
    public String updatePost(@ModelAttribute("Posts") Posts post) {
        repo.save(post);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
