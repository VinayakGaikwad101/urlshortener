package com.vinayak.urlshortener.controller;

import com.vinayak.urlshortener.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UrlController {
    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @GetMapping("/")
    public String index(HttpServletRequest request, Model model) {
        String baseUrl = request.getRequestURL().toString();
        model.addAttribute("baseUrl", baseUrl);
        model.addAttribute("urls", urlService.getAllUrls());
        return "index";
    }

    @PostMapping("/shorten")
    public String shorten(@RequestParam("longUrl") String longUrl,
            HttpServletRequest request,
            Model model) {
        urlService.shortenUrl(longUrl);

        // Dynamically get the base URL (e.g., http://localhost:8080/)
        String baseUrl = request.getRequestURL().toString().replace(request.getRequestURI(), "/");

        model.addAttribute("baseUrl", baseUrl);
        model.addAttribute("urls", urlService.getAllUrls());
        return "index";
    }

    @PostMapping("/delete/{id}")
    public String deleteUrl(@PathVariable Long id) {
        urlService.deleteUrl(id);
        return "redirect:/";
    }

    @GetMapping("/{code}")
    public String redirect(@PathVariable String code) {
        String original = urlService.getOriginalUrl(code);
        return original != null ? "redirect:" + original : "redirect:/";
    }
}