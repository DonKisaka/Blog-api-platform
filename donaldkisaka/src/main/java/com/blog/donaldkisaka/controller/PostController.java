package com.blog.donaldkisaka.controller;

import com.blog.donaldkisaka.Service.PostService;
import com.blog.donaldkisaka.dto.CreatePost;
import com.blog.donaldkisaka.dto.UpdatePost;
import com.blog.donaldkisaka.model.Post;
import com.blog.donaldkisaka.model.User;
import com.blog.donaldkisaka.response.PostResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;


    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @Valid @RequestBody CreatePost input, @AuthenticationPrincipal User author
    ) {
        Post createdPost = postService.createPost(input, author.getEmail());
        PostResponse post = mapToPostResponse(createdPost);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);

    }


    @GetMapping("/{Id}")
    public ResponseEntity<PostResponse> getPostById(@PathVariable Long Id) {
        Post post = postService.getPostById(Id, userEmail);
        PostResponse postResponse = new PostResponse(post.getId(), post.getTitle(), post.getContent(), post.getAuthor(), post.getCreatedAt(), post.getPublished());
        return ResponseEntity.ok(postResponse);
    }





    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable Long id, @Valid @RequestBody UpdatePost input,
            @AuthenticationPrincipal User author
    ) {
        Post updatedPost = postService.updatePost(id, input, author.getEmail());
        PostResponse post = new PostResponse(updatedPost.getId(), updatedPost.getTitle(), updatedPost.getContent(), updatedPost.getAuthor(), updatedPost.getCreatedAt(), updatedPost.getPublished());
        return ResponseEntity.ok(post);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDeletePost(@PathVariable Long id, @AuthenticationPrincipal User author) {
        postService.SoftDeletePost(id, author.getEmail());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/publish")
    public ResponseEntity<PostResponse> publishPost(@PathVariable Long id, @AuthenticationPrincipal User author) {
        Post publishedPost = postService.publishPost(id, author.getEmail());
        PostResponse post = new PostResponse(publishedPost.getId(), publishedPost.getTitle(), publishedPost.getContent(), publishedPost.getAuthor(), publishedPost.getCreatedAt(), publishedPost.getPublished());
        return ResponseEntity.ok(post);
    }


}
