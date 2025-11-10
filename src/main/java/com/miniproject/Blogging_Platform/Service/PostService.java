package com.miniproject.Blogging_Platform.Service;

import org.springframework.stereotype.Service;

import com.miniproject.Blogging_Platform.Model.Post;
import com.miniproject.Blogging_Platform.Repository.PostRepository;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post createPost(Post post) {
        return postRepository.save(post);
    }
    
    public Post getPostById(Long id) {
    	 Optional<Post> optionalPost = postRepository.findById(id);
         if (optionalPost.isPresent()) {
             Post post = optionalPost.get();
             post.setViewsCount(post.getViewsCount() + 1);
         
         return postRepository.save(post);
    } else {
        throw new EntityNotFoundException("Post Not Found");
    
    }}
    
    @Transactional
	public void likePost(Long postId) {
		Optional<Post> optionalPost = postRepository.findById(postId);
		if(optionalPost.isPresent()) {
			Post post = optionalPost.get();
			post.setLikeCount(post.getLikeCount()+1);
		}
			else {
				throw new EntityNotFoundException("Post not found with id: "+ postId);
			}
	}
	
	public List<Post> searchPosts(String keyword){
		return postRepository.searchPosts(keyword);
	}

	public void deletePostById(Long postId) {
		if(postRepository.existsById(postId)) {
			throw new RuntimeException("Post Not Found");
		}
		postRepository.deleteById(postId);
	}

	public List<Post> getRecentPosts() {
        return postRepository.findRecentPosts();
    }

    public List<Post> getMostLikedPosts() {
        return postRepository.findMostLikedPosts();
    }
    
    public List<Post> getMostViewedPosts() {
        return postRepository.findMostViewedPosts();
    }

}
