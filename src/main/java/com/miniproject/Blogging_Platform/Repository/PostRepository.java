package com.miniproject.Blogging_Platform.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

import com.miniproject.Blogging_Platform.Model.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
	
	@Query("SELECT p FROM Post p WHERE " + 
		       "LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(p.subject) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
		List<Post> searchPosts(@Param("keyword") String keyword);

	
	List<Post> findAllByTitleContaining(String title); 
	
	 @Query("SELECT p FROM Post p ORDER BY p.id DESC")
	    List<Post> findRecentPosts();

	    @Query("SELECT p FROM Post p ORDER BY p.likeCount DESC")
	    List<Post> findMostLikedPosts();
	    
	    @Query("SELECT p FROM Post p ORDER BY p.viewsCount DESC")
	    List<Post> findMostViewedPosts();
	    
	    
	    @Query("SELECT p FROM Post p WHERE p.category = :categoryName")
	    List<Post> findByCategory(@Param("categoryName") String categoryName);


	    

}