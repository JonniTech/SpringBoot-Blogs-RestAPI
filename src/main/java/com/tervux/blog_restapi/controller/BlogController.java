package com.tervux.blog_restapi.controller;

import com.tervux.blog_restapi.dto.BlogRequestDto;
import com.tervux.blog_restapi.dto.BlogResponseDto;
import com.tervux.blog_restapi.entity.User;
import com.tervux.blog_restapi.service.BlogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
@Tag(name = "Blogs", description = "Blog management APIs")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @Operation(summary = "Create a new blog")
    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BlogResponseDto> createBlog(
            @Valid @RequestBody BlogRequestDto blogRequestDto,
            @AuthenticationPrincipal User currentUser
    ) {
        BlogResponseDto createdBlog = blogService.createBlog(blogRequestDto, currentUser);
        return new ResponseEntity<>(createdBlog, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all blogs")
    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<BlogResponseDto>> getAllBlogs() {
        List<BlogResponseDto> blogs = blogService.getAllBlogs();
        return ResponseEntity.ok(blogs);
    }

    @Operation(summary = "Get blog by id")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BlogResponseDto> getBlogById(@PathVariable Long id) {
        BlogResponseDto blog = blogService.getBlogById(id);
        return ResponseEntity.ok(blog);
    }

    @Operation(summary = "Update blog by id")
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BlogResponseDto> updateBlog(
            @PathVariable Long id,
            @Valid @RequestBody BlogRequestDto blogRequestDto,
            @AuthenticationPrincipal User currentUser
    ) {
        BlogResponseDto updatedBlog = blogService.updateBlog(id, blogRequestDto, currentUser);
        return ResponseEntity.ok(updatedBlog);
    }

    @Operation(summary = "Delete blog by id")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<String> deleteBlog(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser
    ) {
        blogService.deleteBlog(id, currentUser);
        return ResponseEntity.ok("Blog deleted successfully");
    }
}