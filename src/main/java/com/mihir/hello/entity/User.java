package com.mihir.hello.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

// 5. ENTITY - Database Table
@Entity  // Marks this as a database table
@Table(name = "users")  // Optional: specify table name
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id  // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment
    private Long id;

    @Column(nullable = false)  // NOT NULL constraint
    private String name;

    @Column(nullable = false, unique = true)  // NOT NULL + UNIQUE constraint
    private String email;

    private Integer age;

    @CreatedDate  // Automatically set creation time
    private LocalDateTime createdAt;

    @LastModifiedDate  // Automatically update modification time
    private LocalDateTime updatedAt;

}
