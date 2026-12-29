package uz.pdp.linkshortly.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.linkshortly.repository.UrlMappingRepository;

import uz.pdp.linkshortly.service.UrlValidator;
import java.net.URI;

/**
 * Created by: suhrob
 */

@RestController
public class RedirectController {

    @Autowired
    private UrlMappingRepository repository;

@GetMapping("/r/{shortCode}")
    public ResponseEntity<?> redirectToOriginal(@PathVariable String shortCode) {
        return repository.findByShortCode(shortCode)
                .<ResponseEntity<?>>map(urlMapping -> {
                    try {
                        URI destination = UrlValidator.parse(urlMapping.getOriginalUrl());
                        return ResponseEntity.status(302).location(destination).build();
                    } catch (IllegalArgumentException e) {
                        return ResponseEntity.badRequest().build();
                    }
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
