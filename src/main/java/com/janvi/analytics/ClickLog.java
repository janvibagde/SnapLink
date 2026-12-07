package com.janvi.analytics;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="click_logs")
public class ClickLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String shortCode;

    private LocalDateTime clickedAt;
    private String device;

    public Long getId() { return id; }
    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
    public LocalDateTime getClickedAt() { return clickedAt; }
    public void setClickedAt(LocalDateTime clickedAt) { this.clickedAt = clickedAt; }
    public String getDevice() { return device; }
    public void setDevice(String device) { this.device = device; }
}
