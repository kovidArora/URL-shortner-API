package com.kovid.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kovid.demo.services.URLService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/urls")
public class URLController  {
        private final URLService urlService;

        public URLController (URLService urlService) {
            this.urlService = urlService;
        }
        @GetMapping("/{shortCode}")
        public String getOriginalURL(@PathVariable String shortCode) {
            return urlService.getOriginalURL(shortCode);
        }
        
        @PostMapping
        public String shortenURL(@RequestBody String originalURL) {
            return urlService.shortenURL(originalURL);
        }
        
}
