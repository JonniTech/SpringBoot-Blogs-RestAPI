package com.tervux.blog_restapi.service;

import com.tervux.blog_restapi.dto.BlogRequestDto;
import com.tervux.blog_restapi.dto.BlogResponseDto;
import com.tervux.blog_restapi.entity.Blog;
import com.tervux.blog_restapi.entity.Role;
import com.tervux.blog_restapi.entity.User;
import com.tervux.blog_restapi.exception.ResourceNotFoundException;
import com.tervux.blog_restapi.repository.BlogRepository;
import org.springframework.stereotype.Service;
import com.tervux.blog_restapi.exception.AccessDeniedException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlogServiceImpl implements BlogService {

    private final BlogRepository blogRepository;

    public BlogServiceImpl(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    @Override
    public BlogResponseDto createBlog(BlogRequestDto blogRequestDto, User currentUser) {
        Blog blog = new Blog();
        blog.setTitle(blogRequestDto.getTitle());
        blog.setContent(blogRequestDto.getContent());
        blog.setAuthor(currentUser);

        Blog savedBlog = blogRepository.save(blog);

        return mapToResponseDto(savedBlog);
    }

    @Override
    public List<BlogResponseDto> getAllBlogs() {
        List<Blog> blogs = blogRepository.findAll();

        return blogs.stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlogResponseDto getBlogById(Long blogId) {
        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found with id: " + blogId));

        return mapToResponseDto(blog);
    }

    @Override
    public BlogResponseDto updateBlog(Long blogId, BlogRequestDto blogRequestDto, User currentUser) {
        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found with id: " + blogId));

        boolean isAdmin = currentUser.getRole() == Role.ROLE_ADMIN;
        boolean isOwner = blog.getAuthor().getId().equals(currentUser.getId());

        if (!isAdmin && !isOwner) {
            throw new AccessDeniedException("You are not allowed to update this blog");
        }

        blog.setTitle(blogRequestDto.getTitle());
        blog.setContent(blogRequestDto.getContent());

        Blog updatedBlog = blogRepository.save(blog);

        return mapToResponseDto(updatedBlog);
    }

    @Override
    public void deleteBlog(Long blogId, User currentUser) {
        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found with id: " + blogId));

        boolean isAdmin = currentUser.getRole() == Role.ROLE_ADMIN;
        boolean isOwner = blog.getAuthor().getId().equals(currentUser.getId());

        if (!isAdmin && !isOwner) {
            throw new AccessDeniedException("You are not allowed to delete this blog");
        }

        blogRepository.delete(blog);
    }

    private BlogResponseDto mapToResponseDto(Blog blog) {
        BlogResponseDto dto = new BlogResponseDto();
        dto.setId(blog.getId());
        dto.setTitle(blog.getTitle());
        dto.setContent(blog.getContent());
        dto.setAuthorName(blog.getAuthor().getName());
        dto.setAuthorEmail(blog.getAuthor().getEmail());
        dto.setCreatedAt(blog.getCreatedAt());
        dto.setUpdatedAt(blog.getUpdatedAt());

        return dto;
    }
}