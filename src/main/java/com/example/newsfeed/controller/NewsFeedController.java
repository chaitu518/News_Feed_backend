package com.example.newsfeed.controller;

import com.example.newsfeed.Data.GetData;
import com.example.newsfeed.entities.News;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/")
@CrossOrigin(origins = "*")
public class NewsFeedController {

    @Autowired
    GetData getData;

    @GetMapping("hello")
    public String hello() {

        return "Hello World!";
    }
    @GetMapping("news")
    public List<News> getNews() {
        return getData.getDataByCompany();
    }
}
