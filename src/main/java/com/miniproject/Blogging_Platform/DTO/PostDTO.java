package com.miniproject.Blogging_Platform.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.miniproject.Blogging_Platform.Model.Post;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)  // Ignore null values
public class PostDTO {
    private Long id;
    private String title;
    private String subject;
    private String imageUrl;
    private LocalDate date;
    private int likeCount;
    private int viewsCount;
    private String category;
    private String content;
    private String postedBy;

    public PostDTO(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.subject = post.getSubject();
        this.imageUrl = post.getImageUrl();
        this.date = post.getDate();
        this.likeCount = post.getLikeCount();
        this.viewsCount = post.getViewsCount();
        this.category = post.getCategory();
        this.content = post.getContent();
     // Check for null before accessing getUsername()
        this.postedBy = (post.getPostedBy() != null) ? post.getPostedBy().getUsername() : "Anonymous";
}
}