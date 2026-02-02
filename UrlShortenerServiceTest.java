# Minor edit
package com.example.urlshortenerservice.service;

import com.example.urlshortenerservice.UrlShortenerServiceApplication;
import com.example.urlshortenerservice.repository.UrlRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = UrlShortenerServiceApplication.class)
public class UrlShortenerServiceTest {

    @Autowired
    private UrlShortenerService urlShortenerService;

    @Autowired
    private UrlRepository urlRepository;

    @Test
    public void testShortenUrl() {
        String originalUrl = "https://www.example.com";
        String shortUrl = urlShortenerService.shortenUrl(originalUrl);
        String retrievedUrl = urlRepository.getOriginalUrl(shortUrl.substring(24));
        assert originalUrl.equals(retrievedUrl);
    }
}