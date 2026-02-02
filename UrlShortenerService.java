package com.example.urlshortenerservice.service;

import com.example.urlshortenerservice.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Base64;

@Service
public class UrlShortenerService {

    private final UrlRepository urlRepository;

    @Autowired
    public UrlShortenerService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public String shortenUrl(String url) {
        try {
            URI uri = new URI(url);
            String base64Url = Base64.getEncoder().encodeToString(uri.toString().getBytes());
            String shortUrl = base64Url.substring(0, 6);
            urlRepository.saveUrl(shortUrl, url);
            return "http://localhost:8080/redirect/" + shortUrl;
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}