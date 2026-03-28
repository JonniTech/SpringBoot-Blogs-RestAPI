package com.tervux.blog_restapi.repository;

import com.tervux.blog_restapi.entity.Blog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Blog, Long> {

}
