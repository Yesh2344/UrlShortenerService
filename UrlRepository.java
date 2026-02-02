# Minor edit
# Minor edit
package com.example.urlshortenerservice.repository;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UrlRepository {

    private final Map<String, String> urlMap = new HashMap<>();

    public void saveUrl(String shortUrl, String originalUrl) {
        urlMap.put(shortUrl, originalUrl);
    }

    public String getOriginalUrl(String shortUrl) {
        return urlMap.get(shortUrl);
    }
}