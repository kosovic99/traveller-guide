package com.railmetrics.core.api;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Root JAX-RS config.
 * All rest path will be under /api
 */
@ApplicationPath("/api")
public class RailmetricsApplication extends Application {

}
