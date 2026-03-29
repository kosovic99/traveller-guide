package com.railmetrics.core.domain;

public enum ScrapeMode {
    DIRECT,      // railmetrics-core ide direktno na NE /actuator/prometheus
    PROMETHEUS   // railmetrics-core pita Prometheus HTTP API
}