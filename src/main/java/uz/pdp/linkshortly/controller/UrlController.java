package uz.pdp.linkshortly.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import uz.pdp.linkshortly.entity.UrlMapping;
import uz.pdp.linkshortly.service.UrlService;
import uz.pdp.linkshortly.service.UrlValidator;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.net.InetAddress;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/shorten")
    public String shorten(@RequestBody Map<String, String> body) throws Exception {
        String url;
        try {
            url = UrlValidator.parse(body.get("url")).toString();
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid HTTP(S) URL");
        }
        UrlMapping mapping = urlService.createShortUrl(url);


//        return "http://localhost:8080/r/" + mapping.getShortCode();

        String host = InetAddress.getLocalHost().getHostAddress();

        return "http://" + host + ":8080/r/" + mapping.getShortCode();
    }
}
