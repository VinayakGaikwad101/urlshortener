package com.vinayak.urlshortener.service;

import com.vinayak.urlshortener.model.Url;
import com.vinayak.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class UrlService {
    private final UrlRepository urlRepository;
    private final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public String shortenUrl(String longUrl) {
        String code = generateCode();
        Url url = new Url();
        url.setLongUrl(longUrl);
        url.setShortCode(code);
        urlRepository.save(url);
        return code;
    }

    private String generateCode() {
        StringBuilder sb = new StringBuilder();
        Random rnd = new Random();
        for (int i = 0; i < 6; i++) {
            sb.append(ALPHABET.charAt(rnd.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }

    public List<Url> getAllUrls() {
        return urlRepository.findAll();
    }

    public void deleteUrl(Long id) {
        urlRepository.deleteById(id);
    }

    public String getOriginalUrl(String code) {
        return urlRepository.findByShortCode(code)
                .map(Url::getLongUrl)
                .orElse(null);
    }
}