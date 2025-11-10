package com.miniproject.Blogging_Platform.DTO;

import lombok.Data;

@Data
public class CommentRequest {
    private String content;
    private Long userId;
    private Long postId;
}
