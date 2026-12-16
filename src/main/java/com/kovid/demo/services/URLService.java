package com.kovid.demo.services;

import org.springframework.stereotype.Service;
import com.kovid.demo.model.URL;
import com.kovid.demo.repositories.URLRepository;
import java.util.Optional;

@Service // Tells Spring to manage this class
public class URLService {
    private final URLRepository urlRepository;

    // Constructor injection: Spring supplies the repository automatically
    public URLService(URLRepository urlRepository) {
        this.urlRepository = urlRepository;
    }
        // 1. Receives the original URL
    public String shortenURL(String originalUrl) {
        String shortCode =  generateShortCode();
        saveURL(originalUrl, shortCode);
        return "http://localhost:8080/" + shortCode;
    }

    // 2. Generates a unique short code
    private String generateShortCode() {
        // Characters allowed in our short codes
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        // Generates random numbers
        java.security.SecureRandom random = new java.security.SecureRandom();

        StringBuilder code = new StringBuilder();

        // Generate a 7-character code
        for (int i = 0; i < 7; i++) {
            int index = random.nextInt(characters.length());
            code.append(characters.charAt(index));
        }

        return code.toString();
    }

    // 3. Saves the URL and short code to the database
    private void saveURL(String originalUrl, String shortCode) {
        URL url = new URL();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);

        urlRepository.save(url);
    }

    // 4. Retrieves the original URL using a short code
    public String getOriginalURL(String shortCode) {

        Optional<URL> result = urlRepository.findByShortCode(shortCode);

        if (result.isPresent()) {
            URL url = result.get();
            return url.getOriginalUrl();
        }
        else  throw new RuntimeException("Short URL not found: " + shortCode);    
    }
}