package com.example.newsfeed.Data;

import com.example.newsfeed.entities.News;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class GetData {

    public List<News> getData(){
        return Arrays.asList(
                new News(
                        "a8b2f5c9-1f76-4d8b-bc60-19e8d07d7a7b",
                        "Example headline",
                        "Short summary of the article.",
                        "https://example.com/news/abc",
                        "https://cdn.example.com/img-abc.jpg",
                        "Reuters",
                        "John Doe",
                        "technology",
                        "2025-10-27T09:15:00Z"
                ),
                new News(
                        "b1c3d6e7-2a88-4f99-8b77-0c1d2e3f4a5b",
                        "Market opens higher as tech rallies",
                        "Stocks edge up led by large-cap tech names.",
                        "https://example.com/news/market-opens-higher",
                        "https://cdn.example.com/img-market.jpg",
                        "Bloomberg",
                        "Jane Smith",
                        "business",
                        "2025-10-27T08:05:10Z"
                ),
                new News(
                        "c2d4e6f8-3b99-5a10-9c88-1d2e3f4a5b6c",
                        "New AI model sets benchmark record",
                        "Research lab announces state-of-the-art results.",
                        "https://example.com/news/ai-benchmark",
                        "https://cdn.example.com/img-ai.jpg",
                        "The Verge",
                        "Alex Lee",
                        "science",
                        "2025-10-26T17:42:30Z"
                ),
        new News(
                "c2d4e6f8-3b99-5a10-9c88-1d2e3f4a5b6d",
                "New AI model sets benchmark record",
                "Research lab announces state-of-the-art results.",
                "https://example.com/news/ai-benchmark",
                "https://cdn.example.com/img-ai.jpg",
                "The Verge",
                "Alex Lee",
                "science",
                "2025-10-26T17:42:30Z"
        ),
        new News(
                "c2d4e6f8-3b99-5a10-9c88-1d2e3f4a5b6e",
                "New AI model sets benchmark record",
                "Research lab announces state-of-the-art results.",
                "https://example.com/news/ai-benchmark",
                "https://cdn.example.com/img-ai.jpg",
                "The Verge",
                "Alex Lee",
                "science",
                "2025-10-26T17:42:30Z"
        ),
        new News(
                "c2d4e6f8-3b99-5a10-9c88-1d2e3f4a5b6f",
                "New AI model sets benchmark record",
                "Research lab announces state-of-the-art results.",
                "https://example.com/news/ai-benchmark",
                "https://cdn.example.com/img-ai.jpg",
                "The Verge",
                "Alex Lee",
                "science",
                "2025-10-26T17:42:30Z"
        )
        );
    }

}
