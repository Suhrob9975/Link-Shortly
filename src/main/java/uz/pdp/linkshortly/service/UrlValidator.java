package uz.pdp.linkshortly.service;

import java.net.URI;

public final class UrlValidator {
    private UrlValidator() {}

    public static URI parse(String value) {
        if (value == null) throw new IllegalArgumentException("URL is required");
        String trimmed = value.trim();
        if (trimmed.isEmpty() || trimmed.length() > 255) {
            throw new IllegalArgumentException("URL must be between 1 and 255 characters");
        }
        URI uri = URI.create(trimmed);
        String scheme = uri.getScheme();
        if (!("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                || uri.getHost() == null || uri.getRawUserInfo() != null) {
            throw new IllegalArgumentException("Only HTTP(S) URLs with a valid host are supported");
        }
        return uri;
    }
}
