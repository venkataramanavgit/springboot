package com.springboot.Blog.repositories;

import com.springboot.Blog.entities.Blog;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogReposistory extends JpaRepository<Blog,Long> {

}
