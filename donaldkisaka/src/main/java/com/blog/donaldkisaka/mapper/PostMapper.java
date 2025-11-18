package com.blog.donaldkisaka.mapper;

import com.blog.donaldkisaka.model.Post;
import com.blog.donaldkisaka.response.AuthorInfo;
import com.blog.donaldkisaka.response.PostResponse;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {
    private PostResponse mapToPostResponse(Post post) {
        AuthorInfo authorInfo = new AuthorInfo(
                post.getAuthor().getId(),
                post.getAuthor().getUsername(),
                post.getAuthor().getEmail()
        );

        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                authorInfo,  // Safe - no password exposed
                post.getPublished(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}
