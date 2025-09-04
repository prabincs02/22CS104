package com.example.urlshortener.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UrlService {

    private final Map<String, String> urlStore = new HashMap<>();
    private int idCounter = 0;

    public String shortenUrl(String originalUrl) {
        String shortUrl = "http://short.url/" + idCounter++;
        urlStore.put(shortUrl, originalUrl);
        return shortUrl;
    }

    public String retrieveOriginalUrl(String shortUrl) {
        return urlStore.get(shortUrl);
    }
}