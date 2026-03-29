package com.railmetrics.core.api.dto;

import com.railmetrics.core.domain.DeviceType;
import com.railmetrics.core.domain.ScrapeMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DeviceCreateRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotNull
    private DeviceType type;

    @Size(max = 255)
    private String location;

    @NotBlank
    @Size(max = 255)
    private String baseUrl;

    @NotNull
    private ScrapeMode scrapeMode;

    // getteri/setteri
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
}
