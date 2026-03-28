package com.tervux.blog_restapi.service;

import com.tervux.blog_restapi.dto.BlogRequestDto;
import com.tervux.blog_restapi.dto.BlogResponseDto;
import com.tervux.blog_restapi.entity.User;

import java.util.List;

public interface BlogService {

    BlogResponseDto createBlog(BlogRequestDto blogRequestDto, User currentUser);

    List<BlogResponseDto> getAllBlogs();

    BlogResponseDto getBlogById(Long blogId);

    BlogResponseDto updateBlog(Long blogId, BlogRequestDto blogRequestDto, User currentUser);

    void deleteBlog(Long blogId, User currentUser);
}