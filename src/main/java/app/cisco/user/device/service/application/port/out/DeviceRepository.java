package app.cisco.user.device.service.application.port.out;


import app.cisco.user.device.service.domain.model.Device;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeviceRepository {

    Device save(Device device);

    void delete(Device device);

    List<Device> findByUserId(UUID userId);

    Optional<Device> findByIdAndUserId(UUID deviceId, UUID userId);
}
