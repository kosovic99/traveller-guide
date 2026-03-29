package com.railmetrics.core.api;

import com.railmetrics.core.api.dto.DeviceCreateRequest;
import com.railmetrics.core.api.dto.DeviceResponse;
import com.railmetrics.core.application.DeviceService;
import com.railmetrics.core.domain.Device;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Path("/v1/devices")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class DeviceResource {

    @Inject
    DeviceService deviceService;

    @Context
    UriInfo uriInfo;

    @POST
    public Response createDevice(@Valid DeviceCreateRequest request) {
        Device created = deviceService.createDevice(request);
        URI location = uriInfo.getAbsolutePathBuilder()
                .path(String.valueOf(created.getId()))
                .build();
        return Response.created(location)
                .entity(toResponse(created))
                .build();
    }

    @GET
    public List<DeviceResponse> listDevices() {
        return deviceService.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    public Response getDevice(@PathParam("id") Long id) {
        return deviceService.findById(id)
                .map(d -> Response.ok(toResponse(d)).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    private DeviceResponse toResponse(Device d) {
        DeviceResponse dto = new DeviceResponse();
        dto.setId(d.getId());
        dto.setName(d.getName());
        dto.setType(d.getType());
        dto.setLocation(d.getLocation());
        dto.setBaseUrl(d.getBaseUrl());
        dto.setScrapeMode(d.getScrapeMode());
        dto.setEnabled(d.isEnabled());
        dto.setCreatedAt(d.getCreatedAt());
        dto.setUpdatedAt(d.getUpdatedAt());
        return dto;
    }
}
