package com.miniproject.Blogging_Platform.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miniproject.Blogging_Platform.DTO.CommentDTO;
import com.miniproject.Blogging_Platform.DTO.CommentRequest;
import com.miniproject.Blogging_Platform.Model.Comment;
import com.miniproject.Blogging_Platform.Model.Post;
import com.miniproject.Blogging_Platform.Model.User;
import com.miniproject.Blogging_Platform.Repository.CommentRepository;
import com.miniproject.Blogging_Platform.Repository.PostRepository;
import com.miniproject.Blogging_Platform.Repository.UserRepository;
import com.miniproject.Blogging_Platform.Service.CommentService;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    private final CommentService commentService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private CommentRepository commentRepository;
    

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<CommentDTO> getAllComments() {
        return commentService.getAllComments()
                .stream()
                .map(CommentDTO::new)
                .collect(Collectors.toList());
    }

//    @PostMapping
//    public ResponseEntity<?> createComment(@RequestBody CommentRequest commentRequest) {
//        User user = userRepository.findById(commentRequest.getUserId())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        Post post = postRepository.findById(commentRequest.getPostId())
//                .orElseThrow(() -> new RuntimeException("Post not found"));
//
//        Comment comment = new Comment();
//        comment.setPostedBy(user);
//        comment.setPost(post);
//        comment.setContent(commentRequest.getContent());
//       
//        Comment savedComment = commentRepository.save(comment);
//        return ResponseEntity.ok(savedComment);
//    }
    
    
    @PostMapping
    public ResponseEntity<?> createComment(@RequestBody Comment comment) {
        if (comment.getPostedBy() == null || comment.getPostedBy().getId() == null) {
            return ResponseEntity.badRequest().body("User ID must not be null");
        }

        Optional<User> userOptional = userRepository.findById(comment.getPostedBy().getId());
        Optional<Post> postOptional = postRepository.findById(comment.getPost().getId());

        if (!userOptional.isPresent() || !postOptional.isPresent()) {
            return ResponseEntity.badRequest().body("User or Post not found");
        }

        comment.setPostedBy(userOptional.get());
        comment.setPost(postOptional.get());

        Comment savedComment = commentRepository.save(comment);
        return ResponseEntity.ok(savedComment);
    }

    
    
    @GetMapping("post/{postId}")
    public List<Comment> getCommentsByPostId(@PathVariable Long postId) {
        return commentService.getCommentsByPostId(postId);
    }

}
