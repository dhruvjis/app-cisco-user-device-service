package app.cisco.user.device.service.adapter.out.persistence;

import app.cisco.user.device.service.domain.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

interface JpaDeviceRepository extends JpaRepository<Device, UUID> {

    List<Device> findByUserId(UUID userId);

    Optional<Device> findByIdAndUserId(UUID deviceId, UUID userId);
}
