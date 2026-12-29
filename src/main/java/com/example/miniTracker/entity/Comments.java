package com.example.miniTracker.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="comments")
@Getter @Setter @NoArgsConstructor
public class Comments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length=2000)
    private String text;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch=FetchType.LAZY, optional = false)
    @JoinColumn(name= "task_id")
    private Task task;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="author_id")
    private User author;

    @PrePersist
    void onCreate(){
        if(createdAt == null) createdAt = LocalDateTime.now();
    }
}
