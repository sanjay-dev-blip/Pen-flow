package com.miniproject.Blogging_Platform.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.miniproject.Blogging_Platform.Model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
	
	List<Comment> findByPostId(Long postId);
}