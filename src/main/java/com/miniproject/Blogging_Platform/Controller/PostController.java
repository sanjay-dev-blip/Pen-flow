package com.miniproject.Blogging_Platform.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miniproject.Blogging_Platform.DTO.PostDTO;

import com.miniproject.Blogging_Platform.Repository.PostRepository;
import com.miniproject.Blogging_Platform.Model.Post;
import com.miniproject.Blogging_Platform.Service.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/api/posts")

public class PostController {
    private final PostService postService;
    
    @Autowired
	public PostRepository postRepository;

    public PostController(PostService postService) {
        this.postService = postService;
    }

//    @GetMapping
//    public List<PostDTO> getAllPosts() {
//        List<Post> posts = postService.getAllPosts();
//        return posts.stream().map(PostDTO::new).collect(Collectors.toList());
//    }

    
    @GetMapping
    public List<Map<String, Object>> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        return posts.stream().map(post -> {
            Map<String, Object> postMap = new HashMap<>();
            postMap.put("id", post.getId());
            postMap.put("title", post.getTitle());
            postMap.put("subject", post.getSubject());
            postMap.put("imageUrl", post.getImageUrl());
            postMap.put("date", post.getDate());
            postMap.put("likeCount", post.getLikeCount());
            postMap.put("viewsCount", post.getViewsCount());
            postMap.put("category", post.getCategory());
            postMap.put("content", post.getContent());
            postMap.put("postedBy", post.getPostedBy().getUsername()); // ✅ Fix here
            postMap.put("comments", post.getComments());
            return postMap;
        }).collect(Collectors.toList());
    }

    @PostMapping(consumes = "application/json")  // Explicitly set content type
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        Post savedPost = postService.createPost(post);
        return ResponseEntity.ok(savedPost);
    }
    
	@GetMapping("/{postId}")
	public ResponseEntity<?> getPostById(@PathVariable Long postId){
		try {
			Post post = postService.getPostById(postId);
			return ResponseEntity.ok(post);
		}catch(EntityNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
    
    @PutMapping("/{postId}/like")
    public ResponseEntity<?> likePost(@PathVariable Long postId) {
        try {
            postService.likePost(postId);
            return ResponseEntity.ok("Post liked successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong!");
        }
    }


	@GetMapping("/search/{keyword}")
	public ResponseEntity<?> searchByName(@PathVariable String keyword){
		try {
			return ResponseEntity.status(HttpStatus.OK).body(postService.searchPosts(keyword));
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@GetMapping("/recent")
    public List<Post> getRecentPosts() {
        return postService.getRecentPosts();
    }

    @GetMapping("/most-liked")
    public List<Post> getMostLikedPosts() {
        return postService.getMostLikedPosts();
    }

    @GetMapping("/most-viewed")
    public List<Post> getMostViewedPosts() {
        return postService.getMostViewedPosts();
    }
	
    @GetMapping("/category/{categoryName}")
    public List<Post> getPostsByCategory(@PathVariable String categoryName) {
        return postRepository.findByCategory(categoryName);
    }
}