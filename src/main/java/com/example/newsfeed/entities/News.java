package com.example.newsfeed.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class News {
    private String id;
    private String title;
    private String summary;
    private String url;
    private String imageUrl;
    private String source;
    private String author;
    private String category;
    private String publishedAt;
}
