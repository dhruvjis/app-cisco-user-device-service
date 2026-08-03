package app.cisco.user.device.service.adapter.out.persistence;

import app.cisco.user.device.service.application.port.out.DeviceRepository;
import app.cisco.user.device.service.domain.model.Device;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class DevicePersistenceAdapter implements DeviceRepository {
    private final JpaDeviceRepository repository;

    public DevicePersistenceAdapter(JpaDeviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Device save(Device device) { return repository.save(device); }

    @Override
    public void delete(Device device) { repository.delete(device); }

    @Override
    public List<Device> findByUserId(UUID userId) { return repository.findByUserId(userId); }

    @Override
    public Optional<Device> findByIdAndUserId(UUID deviceId, UUID userId) {
        return repository.findByIdAndUserId(deviceId, userId);
    }
}
