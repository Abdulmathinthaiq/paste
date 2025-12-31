package com.example.pastebin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pastes")
public class Paste {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime expiration;

    private Integer viewLimit;

    private Integer views = 0;

    private LocalDateTime createdAt;

    // Constructors
    public Paste() {}

    public Paste(String content, LocalDateTime expiration, Integer viewLimit) {
        this.content = content;
        this.expiration = expiration;
        this.viewLimit = viewLimit;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getExpiration() {
        return expiration;
    }

    public void setExpiration(LocalDateTime expiration) {
        this.expiration = expiration;
    }

    public Integer getViewLimit() {
        return viewLimit;
    }

    public void setViewLimit(Integer viewLimit) {
        this.viewLimit = viewLimit;
    }

    public Integer getViews() {
        return views;
    }

    public void setViews(Integer views) {
        this.views = views;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
