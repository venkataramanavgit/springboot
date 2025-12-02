package com.springboot.Blog.Services;

import com.springboot.Blog.entities.Blog;
import com.springboot.Blog.repositories.BlogReposistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class BlogService {

    private final BlogReposistory br;

    @Autowired
    public BlogService(BlogReposistory br) {
        this.br = br;
    }

    public Blog addBlog(Blog blg){
        blg.setId(null);
        blg.setCreatedtime(OffsetDateTime.now());
        return br.save(blg);
    }

    public List<Blog> getBlogs(){
        return br.findAll();
    }

}
