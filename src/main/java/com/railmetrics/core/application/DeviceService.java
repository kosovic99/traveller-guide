package com.railmetrics.core.application;

import com.railmetrics.core.api.dto.DeviceCreateRequest;
import com.railmetrics.core.domain.Device;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class DeviceService {

    @PersistenceContext(unitName = "railmetricsPU")
    private EntityManager em;

    @Transactional
    public Device createDevice(DeviceCreateRequest request) {
        Device device = new Device();
        device.setName(request.getName());
        device.setType(request.getType());
        device.setLocation(request.getLocation());
        device.setBaseUrl(request.getBaseUrl());
        device.setScrapeMode(request.getScrapeMode());
        device.setEnabled(true);

        em.persist(device);
        return device;
    }

    public List<Device> findAll() {
        return em.createQuery("select d from Device d order by d.name", Device.class)
                .getResultList();
    }

    public Optional<Device> findById(Long id) {
        return Optional.ofNullable(em.find(Device.class, id));
    }
}
