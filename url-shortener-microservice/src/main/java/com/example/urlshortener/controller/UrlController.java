package com.example.urlshortener.controller;

import com.example.urlshortener.service.UrlService;
import com.example.urlshortener.model.Url;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/urls")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping
    public ResponseEntity<Url> createShortUrl(@RequestBody Url url) {
        Url shortenedUrl = urlService.shortenUrl(url);
        return ResponseEntity.ok(shortenedUrl);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<String> getOriginalUrl(@PathVariable String shortUrl) {
        String originalUrl = urlService.retrieveOriginalUrl(shortUrl);
        return ResponseEntity.ok(originalUrl);
    }
}