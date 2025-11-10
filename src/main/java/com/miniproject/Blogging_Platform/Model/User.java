package com.miniproject.Blogging_Platform.Model;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String email;
    private String password;

    @JsonIgnore  // Prevents infinite recursion
    @OneToMany(mappedBy = "postedBy", cascade = CascadeType.ALL)
    private List<Post> posts;
}