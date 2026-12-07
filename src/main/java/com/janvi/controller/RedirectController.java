package com.janvi.controller;

import com.janvi.analytics.ClickLog;
import com.janvi.analytics.ClickLogRepository;
import com.janvi.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class RedirectController {

    private final UrlService urlService;
    private final ClickLogRepository clickRepo;

    @GetMapping("/{shortCode:[a-zA-Z0-9_-]{1,30}}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode,
                                         HttpServletRequest request) {
        String target = urlService.getOriginalUrl(shortCode);

        // click save karo (URL mil gaya, tabhi yahan tak pahunche)
        ClickLog log = new ClickLog();
        log.setShortCode(shortCode);
        log.setClickedAt(LocalDateTime.now());
        String ua = request.getHeader("User-Agent");
        log.setDevice(ua != null && ua.toLowerCase().contains("mobi") ? "Mobile" : "Desktop");
        clickRepo.save(log);

        return ResponseEntity.status(HttpStatus.FOUND)   // 302
                .location(URI.create(target))
                .build();
    }

    @GetMapping("/api/analytics/{shortCode}")
    public Map<String, Object> analytics(@PathVariable String shortCode) {
        Map<String, Long> devices = new LinkedHashMap<>();
        for (Object[] row : clickRepo.clicksPerDevice(shortCode)) {
            devices.put(String.valueOf(row[0]), ((Number) row[1]).longValue());
        }
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("shortCode", shortCode);
        result.put("totalClicks", clickRepo.countByShortCode(shortCode));
        result.put("clicksPerDevice", devices);
        return result;
    }
}