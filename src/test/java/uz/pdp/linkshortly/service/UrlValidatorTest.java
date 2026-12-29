package uz.pdp.linkshortly.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UrlValidatorTest {
    @Test
    void acceptsAbsoluteHttpUrls() {
        for (String url : new String[]{"https://example.com", " HTTP://localhost:8080/a?x=1#top ", "https://example.org/a%20b"}) {
            assertEquals(url.trim(), UrlValidator.parse(url).toString());
        }
    }

    @Test
    void rejectsInvalidAndUnsupportedUrls() {
        for (String url : new String[]{null, "", " /relative", "javascript:alert(1)", "ftp://example.com",
                "https:///path", "https://user@example.org", "https://example.com/a b",
                "https://example.com/" + "a".repeat(255)}) {
            assertThrows(IllegalArgumentException.class, () -> UrlValidator.parse(url));
        }
    }
}
