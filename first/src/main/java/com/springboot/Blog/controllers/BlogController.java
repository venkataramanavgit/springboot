package com.springboot.Blog.controllers;


import com.springboot.Blog.Services.BlogService;
import com.springboot.Blog.entities.Blog;
import com.springboot.Blog.repositories.BlogReposistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blog")
public class BlogController {

    private final BlogService bs;

    @Autowired
    public BlogController(BlogService bs) {
        this.bs = bs;
    }


    @GetMapping
    public ResponseEntity<List<Blog>> getAllBlogs(){

        return ResponseEntity.ok(bs.getBlogs());

    }

    @PostMapping
    public ResponseEntity<Blog> addBlog(@RequestBody Blog bg){
        Blog blg=bs.addBlog(bg);
        return ResponseEntity.status(HttpStatus.CREATED).body(blg);
    }
}
