package com.railmetrics.core.api.dto;

import com.railmetrics.core.domain.DeviceType;
import com.railmetrics.core.domain.ScrapeMode;

import java.time.OffsetDateTime;


public class DeviceResponse {

    private Long id;
    private String name;
    private DeviceType type;
    private String location;
    private String baseUrl;
    private ScrapeMode scrapeMode;
    private boolean enabled;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    // getteri/setteri
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public DeviceType getType() { return type; }
    public void setType(DeviceType type) { this.type = type; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public ScrapeMode getScrapeMode() { return scrapeMode; }
    public void setScrapeMode(ScrapeMode scrapeMode) { this.scrapeMode = scrapeMode; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
