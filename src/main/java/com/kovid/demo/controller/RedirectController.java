package com.kovid.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.kovid.demo.services.URLService;

import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class RedirectController {

    private final URLService urlService;

    public RedirectController(URLService urlService) {
        this.urlService = urlService;
    }

    @GetMapping("/{shortCode}")
    public RedirectView redirectURL(@PathVariable String shortCode) {
        String originalURL = urlService.getOriginalURL(shortCode);
        return new RedirectView(originalURL);
    }
}