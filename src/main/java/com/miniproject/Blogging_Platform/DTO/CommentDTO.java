package com.miniproject.Blogging_Platform.DTO;

import java.time.LocalDateTime;
import java.util.Date;

import com.miniproject.Blogging_Platform.Model.Comment;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentDTO {
    private Long id;
    private String content;
   
    private String postedBy; // Only username

    public CommentDTO(Comment comment) {
        this.id = comment.getId();
        this.content = comment.getContent();
       
        this.postedBy = comment.getPostedBy().getUsername(); // Extract only username
    }
}
