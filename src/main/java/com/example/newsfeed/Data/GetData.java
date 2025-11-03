package com.example.newsfeed.Data;

import com.example.newsfeed.entities.News;
import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;
import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.ByteArrayInputStream;

import java.time.Duration;
import java.util.*;

@Service
public class GetData {
    final private WebClient webClient;
    @Value("${rss.url:https://news.google.com/rss?hl=en-IN&gl=IN&ceid=IN:en}")
    private String rssurl;
    public GetData(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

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
    // Getting data from Google News with RSS feed using WebClient
    public List<News> getDataByCompany(){
        // Dummy implementation for example purposes
        byte[] body =webClient.get()
                .uri(rssurl)
                .retrieve()
                .bodyToMono(byte[].class)
                .block(Duration.ofSeconds(10));
        List<News> newsList = new ArrayList<>();
        SyndFeed feed;
        if(body == null || body.length == 0)
            return new ArrayList<>();
        List<Map<String, Object>> items;
        try{
            XmlReader xmlReader = new XmlReader(new ByteArrayInputStream(body));
            SyndFeedInput input = new SyndFeedInput();
            feed = input.build(xmlReader);
            //System.out.println("Feed Title: " + feed.getTitle());
            items = feed.getEntries().stream().map(entry -> {
                Map<String, Object> item = new HashMap<>();
                item.put("title", entry.getTitle());
                item.put("url", entry.getLink());
                item.put("pubDate", entry.getPublishedDate());

                String desc = entry.getDescription() != null ? entry.getDescription().getValue() : null;
                if (desc == null && !entry.getContents().isEmpty()) desc = entry.getContents().get(0).getValue();

                String imageUrl = null;
                if (desc != null) {
                    var doc = Jsoup.parse(desc);
                    item.put("summary", doc.text());
                    imageUrl = doc.select("img").attr("src");
                } else {
                    item.put("summary", null);
                }

                if ((imageUrl == null || imageUrl.isBlank()) && entry.getLink() != null) {
                    try {
                        imageUrl = Jsoup.connect(entry.getLink())
                                .timeout(1000)
                                .get()
                                .select("meta[property=og:image]")
                                .attr("content");

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                item.put("imageUrl", (imageUrl == null || imageUrl.isBlank()) ? null : imageUrl);

                if (entry.getSource().getUri() != null) {
                    item.put("source", entry.getSource().getUri());
                } else {
                    item.put("source", "Unknown");
                }
                return item;
            }).toList();
            if(!items.isEmpty()){
                items.forEach(e->{
                    String imageUrl = null;
                    Object rawImage = e.get("imageUrl");
                    if (rawImage instanceof String raw) {
                        raw = raw.trim();
                        imageUrl = raw.isEmpty() ? null : raw;
                    }
                    newsList.add(new News(
                            UUID.randomUUID().toString(),
                            e.get("title") != null ? e.get("title").toString() : "",
                            e.get("summary") != null ? e.get("summary").toString() : "",
                            e.get("url") != null ? e.get("url").toString() : "",
                            imageUrl,
                            "Unknown",
                            "Unknown",
                            "general",
                            e.get("pubDate") != null ? e.get("pubDate").toString() : ""
                    ));
                });
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
//        newsList.forEach(e->{
//            System.out.println(e.getTitle()+" - "+e.getPublishedAt());
//            System.out.println("img: "+e.getImageUrl()+" ");
//        });

        //System.out.println(new String(body));
        return newsList;
    }


}
